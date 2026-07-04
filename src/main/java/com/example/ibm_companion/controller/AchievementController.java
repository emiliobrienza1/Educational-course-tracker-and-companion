package com.example.ibm_companion.controller;

import com.example.ibm_companion.IbmCompanionApplication;
import com.example.ibm_companion.model.Achievement;
import com.example.ibm_companion.model.Course;
import com.example.ibm_companion.model.User;
import com.example.ibm_companion.repository.AchievementRepository;
import com.example.ibm_companion.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class AchievementController {
    @Autowired
    private AchievementRepository achievementRepository;

    @Autowired
    private UserRepository userRepository;

    @RequestMapping("/achievements")
    public String home(Model model, HttpSession session) {
        // Get the static list of all achievements
        List<Achievement> allAchievements = IbmCompanionApplication.achievements;

        // Check if user is logged in
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        // Find the user
        Optional<User> userOptional = userRepository.findById(userId);
        if (!userOptional.isPresent()) {
            // User not found - add empty list to model to avoid null errors
            model.addAttribute("items", allAchievements);
            model.addAttribute("completed", Collections.emptyList());
            return "course/achievements";
        }

        // User exists, get completed achievements from database
        User user = userOptional.get();
        List<Achievement> userCompletedAchievements = achievementRepository.findByUserId(user.getId());

        // Debug logging
        System.out.println("Completed Achievements Count: " + userCompletedAchievements.size());

        // Create a map of completed achievements by their ID for faster lookup
        Map<Integer, Achievement> completedAchievementMap = userCompletedAchievements.stream()
                .collect(Collectors.toMap(Achievement::getAchievementId, a -> a));

        // Create the final list of completed achievements with full details
        List<Achievement> completedWithDetails = new ArrayList<>();

        // Loop through all static achievements
        for (Achievement staticAchievement : allAchievements) {
            int achievementId = staticAchievement.getAchievementId();

            // Check if this achievement is in the user's completed list
            if (completedAchievementMap.containsKey(achievementId)) {
                // This achievement is completed by the user
                // We add the static achievement (with full details) to the completed list
                completedWithDetails.add(staticAchievement);
            }
        }

        // Add both lists to the model
        model.addAttribute("items", allAchievements);
        model.addAttribute("completed", completedWithDetails);

        return "course/achievements";
    }

    //javascript event listeners send requests to this controller for checking achievement
    @PostMapping("/complete/{id}")
    public ResponseEntity<?> completeAchievement(@PathVariable int id, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not logged in");
        }

        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        User user = userOptional.get();

        Optional<Achievement> achievementOptional = IbmCompanionApplication.achievements.stream()
                .filter(a -> a.getAchievementId() == id)
                .findFirst();

        if (achievementOptional.isEmpty()) {
            System.out.println("achievement not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Achievement not found");
        }

        Achievement globalAchievement = achievementOptional.get();

        boolean alreadyCompleted = user.getAchievements().stream()
                .anyMatch(a -> a.getAchievementId() == id);

        if (alreadyCompleted) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Achievement already completed");
        }

        //creating new achievement to save
        Achievement completedAchievement = new Achievement();
        completedAchievement.setAchievementId(globalAchievement.getAchievementId());
        completedAchievement.setAchievementName(globalAchievement.getAchievementName());
        completedAchievement.setAchievementMsg(globalAchievement.getAchievementMsg());
        completedAchievement.setAchievementProgress(100);
        completedAchievement.setAchievementCompleted(true);
        completedAchievement.setUser(user);
        System.out.println("Achievement completed .........................................................................");
        System.out.println("Saving completed achievement: " + completedAchievement);
        user.getAchievements().add(completedAchievement);

        achievementRepository.save(completedAchievement);
        user.setScore(user.getScore() + 20);
        userRepository.save(user);

        return ResponseEntity.ok("Achievement completed");
    }
    //method for checking how many courses user is currently enrolled in, used in achievements related to starting multiple courses
    @GetMapping("/getenrolled")
    public ResponseEntity<?> getEnrolledCourses(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Collections.singletonMap("error", "User not logged in"));
        }

        //validate user presence in database
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Collections.singletonMap("error", "User not found"));
        }

        User user = userOptional.get();
        int enrolledCourses = user.getCourses() != null ? user.getCourses().size() : 0;

        Map<String, Integer> response = new HashMap<>();
        response.put("enrolledCourses", enrolledCourses);

        return ResponseEntity.ok(response);
    }
}
