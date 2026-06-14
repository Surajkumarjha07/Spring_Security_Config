package com.springsecurity.app.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestEndpoint {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Public Endpoint";
    }

    @GetMapping
    public ResponseEntity<?> hello() {
        return ResponseEntity.ok("Hello from service! Service is properly running!");
    }
}
