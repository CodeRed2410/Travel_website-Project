package com.example.travel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.travel.model.User;
import com.example.travel.repository.UserRepository;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/api/register")
    public String registerUser(@RequestParam String username, @RequestParam String email, @RequestParam String password) {
        try {
            User newUser = new User(username, email, password);
            userRepository.save(newUser);
           // Change this line:
            return "redirect:/register.html?error=true#login";
        } catch (Exception e) {
            return "redirect:/register.html?error=true";
        }
    }

    @PostMapping("/api/login")
    public String loginUser(@RequestParam String email, @RequestParam String password) {
        User user = userRepository.findByEmail(email);
        
        // Logic: Check if user exists AND password matches
        if (user != null && user.getPassword().equals(password)) {
            // Success: Redirect to the "Logged In" page
            return "redirect:/login.html"; 
        } else {
            // Failure: Stay on register page with error
            return "redirect:/register.html#login?error=invalid";
        }
    }
}