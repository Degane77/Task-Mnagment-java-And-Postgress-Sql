package com.tesk_managementfull.tesk_management1.controller;

import com.tesk_managementfull.tesk_management1.model.User;
import com.tesk_managementfull.tesk_management1.model.Task;
import com.tesk_managementfull.tesk_management1.service.UserService;
import com.tesk_managementfull.tesk_management1.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private UserService userService;
    @Autowired
    private TaskService taskService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<User> users = userService.getAllUsers();
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("users", users);
        model.addAttribute("tasks", tasks);
        return "admin_dashboard";
    }
} 