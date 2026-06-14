package com.springsecurity.app.Services;

import com.springsecurity.app.DTOs.UserRequest;
import com.springsecurity.app.Entities.User;
import com.springsecurity.app.Repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository UserRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(UserRequest req) {
        try {
            User user = new User();

            user.setEmail(req.getEmail());
            user.setName(req.getName());
            user.setPassword(passwordEncoder.encode(req.getPassword()));
            user.setRole(req.getRole());

            UserRepo.save(user);

            return user;
        }
        catch (Exception e) {
            e.fillInStackTrace();
            return null;
        }
    }

    public User getUserByEmail(String email) {
        Optional<User> optionalUser = UserRepo.findByEmail(email);

        return optionalUser.orElse(null);
    }

    public User deleteUser(String email) {
        Optional<User> user = UserRepo.findByEmail(email);

        if (user.isEmpty()) {
            throw new RuntimeException("User ot found");
        }

        User deletedUser = user.get();

        UserRepo.deleteById(deletedUser.getId());

        return deletedUser;
    }
}
