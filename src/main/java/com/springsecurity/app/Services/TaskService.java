package com.springsecurity.app.Services;

import com.springsecurity.app.DTOs.TaskRequest;
import com.springsecurity.app.Entities.Task;
import com.springsecurity.app.Entities.User;
import com.springsecurity.app.Repositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository TaskRepo;

    @Autowired
    private UserService UserService;

    public Task createTask(TaskRequest req) {
        User user = UserService.getUserByEmail(req.getCreator());

        if (user == null) {
            throw  new RuntimeException("User not found!");
        }

        Task task = new Task();

        task.setTitle(req.getTitle());
        task.setDescription(req.getDescription());
        task.setCreator(user);

        TaskRepo.save(task);

        return task;
    }

    public List<Task> getAllTasks() {
        return TaskRepo.findAll();
    }

    public List<Task> getTasksByUser(User user) {
        return user.getTasks();
    }
}
