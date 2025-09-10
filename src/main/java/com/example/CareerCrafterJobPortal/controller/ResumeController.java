package com.example.CareerCrafterJobPortal.controller;

import com.example.CareerCrafterJobPortal.entity.Resume;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.exception.ApiException;
import com.example.CareerCrafterJobPortal.repository.UserRepository;
import com.example.CareerCrafterJobPortal.service.ResumeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final ResumeService resumeService;
    private final UserRepository userRepository;

    public ResumeController(ResumeService resumeService, UserRepository userRepository) {
        this.resumeService = resumeService; this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('SEEKER')")
    @PostMapping("/upload")
    public ResponseEntity<Resume> upload(@RequestParam("file") MultipartFile file, Authentication auth) throws IOException {
        User user = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        Resume r = resumeService.uploadResume(file, user);
        return ResponseEntity.status(201).body(r);
    }

    @PreAuthorize("hasRole('SEEKER')")
    @GetMapping("/me")
    public ResponseEntity<Resume> myResume(Authentication auth) {
        User user = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        return ResponseEntity.ok(resumeService.getMyResume(user));
    }

    @PreAuthorize("hasRole('SEEKER')")
    @DeleteMapping("/me")
    public ResponseEntity<Map<String,String>> deleteMyResume(Authentication auth) {
        User user = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        resumeService.deleteMyResume(user);
        return ResponseEntity.ok(Map.of("message", "Resume deleted"));
    }
}
