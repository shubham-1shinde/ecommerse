package com.example.ecommerse.service;

import com.example.ecommerse.dto.RegisterRequest;
import com.example.ecommerse.model.User;
import com.example.ecommerse.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequest request) {

        if (userRepository.existsByUsername(
                request.username())) {

            throw new RuntimeException(
                    "Username already exists");
        }

        User user = new User();

        user.setUsername(request.username());

        user.setPassword(
                passwordEncoder.encode(
                        request.password()));

        user.setRole("CUSTOMER");

        userRepository.save(user);
    }
}