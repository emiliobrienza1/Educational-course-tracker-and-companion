package com.example.ibm_companion.controller;

import com.example.ibm_companion.model.Comment;
import com.example.ibm_companion.model.User;
import com.example.ibm_companion.repository.CommentRepository;
import com.example.ibm_companion.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class CommentController {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/course/{courseName}/comments")
    public String viewComments(@PathVariable String courseName, Model model) {
        List<Comment> comments = commentRepository.findByCourseName(courseName);
        model.addAttribute("comments", comments);
        model.addAttribute("courseName", courseName);
        return "course/comments";
    }

    @PostMapping("/course/{courseName}/comments")
    public String submitComment(
            @PathVariable String courseName,
            @RequestParam String username,
            @RequestParam String comment,
            @RequestParam double rating) {

        // Create and save the comment
        Comment newComment = new Comment();
        newComment.setCourseName(courseName);
        newComment.setUsername(username);
        newComment.setComment(comment);
        newComment.setRating(rating);
        newComment.setTimestamp(LocalDateTime.now());
        commentRepository.save(newComment);

        // Update user's score
        User user = userRepository.findByUsername(username);
        if (user != null) {
            user.setScore(user.getScore() + 50);
            userRepository.save(user);
        }

        return "redirect:/course/" + courseName + "/comments";
    }
}