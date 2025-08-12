package com.tesk_managementfull.tesk_management1.controller;

import com.tesk_managementfull.tesk_management1.model.Task;
import com.tesk_managementfull.tesk_management1.model.User;
import com.tesk_managementfull.tesk_management1.service.TaskService;
import com.tesk_managementfull.tesk_management1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.tesk_managementfull.tesk_management1.security.CustomUserDetails;
import java.util.List;

@Controller
public class TaskManagementController {
    @Autowired
    private TaskService taskService;
    @Autowired
    private UserService userService;

    // Admin: List all tasks
    @GetMapping("/admin/tasks")
    public String listTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("users", userService.getAllUsers());
        return "tasks";
    }

    // Admin: Show add form
    @GetMapping("/admin/tasks/add")
    public String showAddForm(Model model) {
        model.addAttribute("task", new Task());
        model.addAttribute("users", userService.getAllUsers());
        return "task_form";
    }

    // Admin: Add task
    @PostMapping("/admin/tasks/add")
    public String addTask(@ModelAttribute Task task, @RequestParam Long assignedUserId) {
        User assignedUser = userService.getUserById(assignedUserId).orElseThrow();
        task.setAssignedUser(assignedUser);
        taskService.createTask(task);
        return "redirect:/admin/tasks";
    }

    // Admin: Show edit form
    @GetMapping("/admin/tasks/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Task task = taskService.getTaskById(id).orElseThrow();
        model.addAttribute("task", task);
        model.addAttribute("users", userService.getAllUsers());
        return "task_form";
    }

    // Admin: Edit task
    @PostMapping("/admin/tasks/edit/{id}")
    public String editTask(@PathVariable Long id, @ModelAttribute Task task, @RequestParam Long assignedUserId) {
        User assignedUser = userService.getUserById(assignedUserId).orElseThrow();
        task.setAssignedUser(assignedUser);
        taskService.updateTask(id, task);
        return "redirect:/admin/tasks";
    }

    // Admin: Delete task
    @PostMapping("/admin/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/admin/tasks";
    }

    // User: Update status only
    @PostMapping("/user/tasks/update-status/{id}")
    public String updateTaskStatus(@PathVariable Long id, @RequestParam Task.Status status, @AuthenticationPrincipal CustomUserDetails userDetails) {
        Task task = taskService.getTaskById(id).orElseThrow();
        if (task.getAssignedUser().getEmail().equals(userDetails.getUsername())) {
            task.setStatus(status);
            taskService.updateTask(id, task);
        }
        return "redirect:/user/dashboard";
    }
} 