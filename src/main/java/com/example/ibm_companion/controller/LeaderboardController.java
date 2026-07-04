package com.example.ibm_companion.controller;

import com.example.ibm_companion.model.User;
import com.example.ibm_companion.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class LeaderboardController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/leaderboard")
    public String showLeaderboard(Model model) {
        // Retrieve users sorted by score in descending order
        List<User> users = userRepository.findAll()
                .stream()
                .sorted((u1, u2) -> Integer.compare(u2.getScore(), u1.getScore()))
                .collect(Collectors.toList());

        model.addAttribute("users", users);
        return "leaderboard";
    }
}