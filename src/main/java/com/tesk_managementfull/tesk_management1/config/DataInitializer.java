package com.tesk_managementfull.tesk_management1.config;

import com.tesk_managementfull.tesk_management1.model.User;
import com.tesk_managementfull.tesk_management1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        String adminEmail = "admin@gmail.com";
        if (userService.getUserByEmail(adminEmail).isEmpty()) {
            User admin = User.builder()
                    .fullName("Admin User")
                    .email(adminEmail)
                    .password(passwordEncoder.encode("admin12"))
                    .role(User.Role.ADMIN)
                    .build();
            userService.createUser(admin);
            System.out.println("Default admin user created: " + adminEmail);
        }
    }
} 