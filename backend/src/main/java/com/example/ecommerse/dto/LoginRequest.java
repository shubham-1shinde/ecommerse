package com.example.ecommerse.dto;

public record LoginRequest(
        String username,
        String password
) {}