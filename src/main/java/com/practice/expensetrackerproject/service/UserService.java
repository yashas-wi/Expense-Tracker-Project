package com.practice.expensetrackerproject.service;

import com.practice.expensetrackerproject.dto.LoginRequestDTO;
import com.practice.expensetrackerproject.entity.User;
import com.practice.expensetrackerproject.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public String register(LoginRequestDTO dto) {

        if (dto.getUsername() == null || dto.getUsername().isBlank())
            throw new IllegalArgumentException("Username cannot be empty");

        if (dto.getPassword() == null || dto.getPassword().isBlank())
            throw new IllegalArgumentException("Password cannot be empty");

        if (dto.getPhoneNumber() == null)
            throw new IllegalArgumentException("Phone number cannot be null");

        if (userRepository.findByUsername(dto.getUsername()).isPresent())
            throw new IllegalArgumentException("Username already exists");

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setActive(false);

        userRepository.save(user);

        return "User registered successfully!";
    }


    public String login(LoginRequestDTO dto) {

        User user = userRepository.findByUsername(dto.getUsername())
                .filter(u -> u.getPhoneNumber().equals(dto.getPhoneNumber())
                        && u.getPassword().equals(dto.getPassword()))
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        user.setActive(true);
        userRepository.save(user);

        return "Login successful!";
    }


    public String logout(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setActive(false);
        userRepository.save(user);

        return "Logout successful!";
    }


    public boolean isUserActive(String username) {
        return userRepository.findByUsername(username)
                .map(User::isActive)
                .orElse(false);
    }
}
