package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find a user by email
    User findByEmail(String email);

    // Search users by username (case-insensitive)
    List<User> findByUsernameContainingIgnoreCase(String username);
}

