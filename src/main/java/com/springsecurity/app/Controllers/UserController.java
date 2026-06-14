package com.springsecurity.app.Controllers;

import com.springsecurity.app.DTOs.UserRequest;
import com.springsecurity.app.Entities.User;
import com.springsecurity.app.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService UserService;

    @PostMapping("/create")
    private ResponseEntity<?> createUser(@RequestBody UserRequest req) {
        User existingUser = UserService.getUserByEmail(req.getEmail());

        if (existingUser != null) {
            return ResponseEntity.ok("User already exists!");
        }

        User user = UserService.createUser(req);

        if (user != null) {
            return ResponseEntity.ok(user);
        }

        return ResponseEntity.ok("Error while creating the user!");
    }

    @GetMapping("/get/{email}")
    private ResponseEntity<?> getUser(@PathVariable String email) {
        User user = UserService.getUserByEmail(email);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String email = auth.getName();

        System.out.println("EMAIL:: " + email);

        User user = UserService.deleteUser(email);

        return ResponseEntity.ok(user);
    }

}
