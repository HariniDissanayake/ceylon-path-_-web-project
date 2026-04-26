package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(User user){
        User existingUser;
        existingUser = userRepository.findByEmail(user.getEmail());
        if(existingUser != null){
            throw new IllegalArgumentException("Email already exists");
        }
        user.setPassword(BCrypt.hashpw(user.getPassword(), BCrypt.gensalt()));
        return userRepository.save(user);
    }
    public User login(String email, String password){
        User user = userRepository.findByEmail(email);
        if(user == null || !BCrypt.checkpw(password, user.getPassword())){
            throw new IllegalArgumentException("Invalid credentials");
        }
        return user;
    }
// Inside com.example.demo.service.UserService

    public long getUserCount() {
        return userRepository.count(); // Spring Data JPA provides this method automatically
    }
    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public User getUserById(long id){
        return userRepository.findById(id).orElse(null);
    }

    public User addUser(User user){
        user.setPassword(BCrypt.hashpw(user.getPassword(), BCrypt.gensalt()));
        return userRepository.save(user);
    }

    public User updateUser(Long id, User updatedUser){
        User user = getUserById(id);
        if(user == null){
            throw new IllegalArgumentException("User not found");
        }
        user.setUsername(updatedUser.getUsername());
        user.setEmail(updatedUser.getEmail());
        if(updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()){
            user.setPassword(BCrypt.hashpw(updatedUser.getPassword(), BCrypt.gensalt()));
        }
        return userRepository.save(user);
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

}

