package com.springsecurity.app.Services;

import com.springsecurity.app.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetails implements UserDetailsService {
    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String email) {

        com.springsecurity.app.Entities.User existingUser =
                userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        return User.builder()
                .username(existingUser.getEmail())
                .password(existingUser.getPassword())
                .roles("USER")
                .build();
    }

}
