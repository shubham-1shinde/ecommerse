package com.example.ecommerse.controller;

import com.example.ecommerse.dto.LoginRequest;
import com.example.ecommerse.dto.LoginResponse;
import com.example.ecommerse.dto.RegisterRequest;
import com.example.ecommerse.security.JwtService;
import com.example.ecommerse.service.UserService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserService userService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    public record MessageResponse(String message) {}

    @PostMapping("/public/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        String token =
                jwtService.generateToken(
                        request.username()
                );

        return new LoginResponse(token);
    }

    @PostMapping("/public/register")
    public MessageResponse register(
            @RequestBody RegisterRequest request) {

        userService.register(request);

        return new MessageResponse(
                "User registered successfully"
        );
    }

    @GetMapping("/auth/me")
    public Map<String, Object> currentUser(
            Authentication authentication) {

        return Map.of(
                "username", authentication.getName(),
                "authorities",
                authentication.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList(),
                "authenticated",
                authentication.isAuthenticated()
        );
    }
    
    @PostMapping("/auth/logout")
    public MessageResponse logout() {
        return new MessageResponse(
                "Logout successful. Remove JWT token from client storage."
        );
    }

    @GetMapping("/debug/headers")
    public Map<String, Object> inspectHeaders(
            Authentication authentication,
            @RequestHeader(value = "X-Trace-Id", required = false)
            String traceId,
            @RequestHeader(value = "X-Test-Mode", required = false)
            String testMode,
            @RequestHeader(value = "X-Correlation-Id", required = false)
            String correlationId,
            @RequestHeader(value = "User-Agent", required = false)
            String userAgent) {

        Map<String, Object> response =
                new LinkedHashMap<>();

        response.put("username",
                authentication.getName());

        response.put("traceId", traceId);
        response.put("testMode", testMode);
        response.put("correlationId", correlationId);
        response.put("userAgent", userAgent);

        return response;
    }
}