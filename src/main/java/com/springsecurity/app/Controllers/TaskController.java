package com.springsecurity.app.Controllers;

import com.springsecurity.app.DTOs.TaskRequest;
import com.springsecurity.app.Entities.Task;
import com.springsecurity.app.Entities.User;
import com.springsecurity.app.Services.TaskService;
import com.springsecurity.app.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService TaskService;

    @Autowired
    private UserService UserService;

    @PostMapping("/create")
    private ResponseEntity<?> createTask(@RequestBody TaskRequest req) {
        Task task = TaskService.createTask(req);

        return ResponseEntity.ok("TASK CREATED:::::::::::: " + task);
    }

    @GetMapping("/get")
    private ResponseEntity<?> getTasks() {
        List<Task> tasks = TaskService.getAllTasks();

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/get/{email}")
    private ResponseEntity<?> getUserTasks(@PathVariable String email) {
        User user = UserService.getUserByEmail(email);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        List<Task> tasks = TaskService.getTasksByUser(user);

        return ResponseEntity.ok(tasks);
    }
}
