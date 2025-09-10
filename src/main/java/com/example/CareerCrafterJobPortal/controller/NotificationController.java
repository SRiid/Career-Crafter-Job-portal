package com.example.CareerCrafterJobPortal.controller;

import com.example.CareerCrafterJobPortal.entity.Notification;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.exception.ApiException;
import com.example.CareerCrafterJobPortal.repository.UserRepository;
import com.example.CareerCrafterJobPortal.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public NotificationController(NotificationService notificationService, UserRepository userRepository) {
        this.notificationService = notificationService; this.userRepository = userRepository;
    }

    @GetMapping("/me")
    public ResponseEntity<List<Notification>> myNotifications(Authentication auth) {
        User user = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        return ResponseEntity.ok(notificationService.getForUser(user));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<Map<String,String>> markRead(@PathVariable Long id) {
        notificationService.markRead(id);
        return ResponseEntity.ok(Map.of("message", "Marked read"));
    }

    // manual creation for testing
    @PostMapping("/create/{userId}")
    public ResponseEntity<Notification> createManual(@PathVariable Long userId, @RequestParam String message) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ApiException("User not found"));
        return ResponseEntity.ok(notificationService.create(user, message));
    }
}
