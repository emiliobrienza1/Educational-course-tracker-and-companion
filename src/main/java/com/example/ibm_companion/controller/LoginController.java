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
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    // Display login page

    @GetMapping("/login")
    public String showLoginPage(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }
    // Process login request

    @PostMapping("/login")
    public String processLogin(@RequestParam("email") String email,
                               @RequestParam("password") String password,
                               Model model,
                               HttpSession session) {
        // Find user by email
        User user = userRepository.findByEmail(email);
        if (user != null) {
            user.setScore(user.getScore() + 10);

            userRepository.save(user);
        }


        // Validate user
        if (user != null && user.getPassword().equals(password)) {
            model.addAttribute("success_login", "Login successful");
            session.setAttribute("userId", user.getId());  // session storage for saving courses
            return "login";
        }
        model.addAttribute("error_login", "Invalid email or password, please try again");
        return "login";
    }


    // Process registration request

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register"; // Ensure register.jsp exists in WEB-INF/views/
    }

    @PostMapping("/register")
    public String processRegister(@RequestParam("username") String username,
                                  @RequestParam("firstName") String firstName,
                                  @RequestParam("lastName") String lastName,
                                  @RequestParam("email") String email,
                                  @RequestParam("password") String password,
                                  Model model) {

        System.out.println("Received: " + ", " + firstName + ", " + lastName + ", " + email);

        // Check if user already exists
        if (userRepository.findByEmail(email) != null) {
            model.addAttribute("error", "Email already registered. Please use a different email");
            return "register";
        }


        // Create new user and save to database

        User user = new User();
        user.setUsername(username);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setPassword(password);
        user.setScore(0); // Initialize score to zero
        userRepository.save(user);

        model.addAttribute("success", "User successfully registered. You can now login");
        return "register";
    }
}