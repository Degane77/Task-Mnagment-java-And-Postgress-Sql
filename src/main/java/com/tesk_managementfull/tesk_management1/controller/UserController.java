package com.tesk_managementfull.tesk_management1.controller;

import com.tesk_managementfull.tesk_management1.model.Task;
import com.tesk_managementfull.tesk_management1.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.tesk_managementfull.tesk_management1.security.CustomUserDetails;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private TaskService taskService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        String email = userDetails.getUsername();
        List<Task> tasks = taskService.getTasksByUserEmail(email);
        model.addAttribute("tasks", tasks);
        return "user_dashboard";
    }
} 