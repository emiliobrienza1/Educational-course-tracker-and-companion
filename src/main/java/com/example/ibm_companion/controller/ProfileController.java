package com.example.ibm_companion.controller;

import com.example.ibm_companion.model.User;
import com.example.ibm_companion.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProfileController {

    @Autowired
    private UserRepository userRepository;
    // Display the user profile page
    @GetMapping("/profile")
    public String showProfile(Model model, HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";

        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return "redirect:/login";

        model.addAttribute("user", user);
        return "profile";
    }

    // Handle profile update (only email and username can be changed)
    @PostMapping("/profile/update")
    public String updateProfile(@RequestParam String email,
                                @RequestParam String username,
                                HttpSession session,
                                Model model) {

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";

        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return "redirect:/login";

        // Update only email and username
        user.setEmail(email);
        user.setUsername(username);

        userRepository.save(user);
        model.addAttribute("message", "Profile updated successfully!");
        model.addAttribute("user", user);
        return "profile";
    }

    // Handle password change functionality
    @PostMapping("/profile/change-password")
    public String changePassword(@RequestParam String oldPassword,
                                 @RequestParam String newPassword,
                                 HttpSession session,
                                 Model model) {

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) return "redirect:/login";

        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return "redirect:/login";

        // Verify old password before updating
        if (!oldPassword.equals(user.getPassword())) {
            model.addAttribute("error", "Current password is incorrect");
            return "profile";
        }
        // Update password
        user.setPassword(newPassword);
        userRepository.save(user);

        model.addAttribute("message", "Password changed successfully!");
        return "profile";
    }
}