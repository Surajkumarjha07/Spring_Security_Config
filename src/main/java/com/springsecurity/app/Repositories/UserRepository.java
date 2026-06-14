package com.springsecurity.app.Repositories;

import com.springsecurity.app.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<com.springsecurity.app.Entities.User> findByEmail(String email);
}
