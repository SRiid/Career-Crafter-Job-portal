package com.example.CareerCrafterJobPortal.controller;

import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        User saved = authService.register(user);
        return ResponseEntity.status(201).body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody Map<String,String> payload) {
        String token = authService.login(payload.get("email"), payload.get("password"));
        return ResponseEntity.ok(Map.of("token", token));
    }
}
