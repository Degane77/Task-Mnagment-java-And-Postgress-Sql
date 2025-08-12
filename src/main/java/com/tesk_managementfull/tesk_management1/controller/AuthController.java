package com.tesk_managementfull.tesk_management1.controller;

import com.tesk_managementfull.tesk_management1.dto.RegisterRequest;
import com.tesk_managementfull.tesk_management1.model.User;
import com.tesk_managementfull.tesk_management1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class AuthController {
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute RegisterRequest registerRequest, Model model) {
        if (userService.getUserByEmail(registerRequest.getEmail()).isPresent()) {
            model.addAttribute("error", "Email already exists");
            return "register";
        }
        User user = User.builder()
                .fullName(registerRequest.getFullName())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(User.Role.USER)
                .build();
        userService.createUser(user);
        model.addAttribute("success", "Registration successful. Please login.");
        return "login";
    }
} 