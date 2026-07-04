package com.example.ibm_companion.controller;

import com.example.ibm_companion.IbmCompanionApplication;
import com.example.ibm_companion.model.Comment;
import com.example.ibm_companion.model.Course;
import com.example.ibm_companion.model.User;
import com.example.ibm_companion.repository.CommentRepository;
import com.example.ibm_companion.repository.CourseRepository;
import com.example.ibm_companion.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
public class MainController {
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CommentRepository commentRepository;

    // Display home page with popular courses
    @RequestMapping("/")
    public String home(Model model) {
        List<Course> courses = IbmCompanionApplication.courses;
//        List<Course> popularCourses = new ArrayList<>();

        // Calculate average ratings for each course
        courses.forEach(course -> {
            List<Comment> comments = commentRepository.findByCourseName(course.getName());
            if (!comments.isEmpty()) {
                double average = comments.stream()
                        .mapToDouble(Comment::getRating)
                        .average()
                        .orElse(0.0);
                course.setRating(Math.round(average));
                course.setProgress();
            }
        });
        // Sort courses by rating in descending order and get the top 3
        List<Course> popularCourses = courses.stream()
                .sorted(Comparator.comparingDouble(Course::getRating).reversed())
                .limit(3)
                .collect(Collectors.toList());


        model.addAttribute("popularCourses",popularCourses);
        model.addAttribute("items", courses);
        return "course/dashboard";
    }

    // Display courses with optional filters
    @RequestMapping("/courses")
    public String index(Model model,
                        @RequestParam(value = "search", required = false) String search,
                        @RequestParam(value = "difficulty", required = false) Integer difficulty) {

        List<Course> courses = IbmCompanionApplication.courses;
        List<Course> filteredCourses = new ArrayList<>(courses);

        // Filter courses based on search input
        if (search != null && !search.isEmpty()) {
            filteredCourses = filteredCourses.stream()
                    .filter(course -> course.getName().toLowerCase().contains(search.toLowerCase()) ||
                            course.getDescription().toLowerCase().contains(search.toLowerCase()))
                    .collect(Collectors.toList());
        }

        // Filter courses based on difficulty level
        if (difficulty != null) {
            filteredCourses = filteredCourses.stream()
                    .filter(course -> course.getDifficulty() == difficulty)
                    .collect(Collectors.toList());
        }

        model.addAttribute("items", filteredCourses);
        model.addAttribute("search", search);
        return "course/results";
    }

    // Start a course and assign it to the user
    @PostMapping("/start/{courseName}")
    public String startCourse(@PathVariable String courseName, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        Optional<Course> existingCourse = courseRepository.findByNameAndUserId(courseName, userId);
        if (existingCourse.isPresent()) {
            return "redirect:/";
        }
        // Check if the user has already started the course
        List<Course> courses = IbmCompanionApplication.courses;
        for (Course course : courses) {
            if (course.getName().equals(courseName)) {
                Optional<User> userOptional = userRepository.findById(userId);
                if (!userOptional.isPresent()) {
                    return "redirect:/login";
                }
                User user = userOptional.get();
                user.setScore(user.getScore() + 10);
                course.setUser(user);
                course.setStartTime();
                courseRepository.save(course);
                return "redirect:" + course.getLink();
            }
        }
        return "redirect:/error";
    }

    // Display enrolled courses for the logged-in user
    @RequestMapping("/enrolled")
    public String enrol(Model model, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        model.addAttribute("items", courseRepository.findByUserId(userId));
        return "course/enrolled";
    }
}