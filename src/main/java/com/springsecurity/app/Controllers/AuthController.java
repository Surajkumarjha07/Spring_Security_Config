package com.springsecurity.app.Controllers;

import com.springsecurity.app.DTOs.AuthRequest;
import com.springsecurity.app.Services.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtService JwtService;

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest.loginRequest req) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            req.getEmail(),
                            req.getPassword()
                    )
            );

            return JwtService.generateToken(req.getEmail());
        }
        catch (Exception e) {
            return "User not found!";
        }
    }
}
