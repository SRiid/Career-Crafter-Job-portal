package com.example.CareerCrafterJobPortal.controller;

import com.example.CareerCrafterJobPortal.entity.SeekerProfile;
import com.example.CareerCrafterJobPortal.service.SeekerProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/seeker/profile")
public class SeekerProfileController {

    private final SeekerProfileService seekerProfileService;

    public SeekerProfileController(SeekerProfileService seekerProfileService) {
        this.seekerProfileService = seekerProfileService;
    }

    // 🔹 Create or Update profile
    @PreAuthorize("hasRole('SEEKER')")
    @PostMapping
    public ResponseEntity<SeekerProfile> createOrUpdateProfile(@RequestBody SeekerProfile profile,
                                                               Authentication authentication) {
        String email = authentication.getName(); // ✅ email from JWT principal
        SeekerProfile saved = seekerProfileService.createOrUpdateProfile(email, profile);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 🔹 Get my profile
    @PreAuthorize("hasRole('SEEKER')")
    @GetMapping("/me")
    public ResponseEntity<SeekerProfile> getMyProfile(Authentication authentication) {
        String email = authentication.getName(); // ✅
        Optional<SeekerProfile> profile = seekerProfileService.getProfileByEmail(email);
        return profile.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Delete profile
    @PreAuthorize("hasRole('SEEKER')")
    @DeleteMapping
    public ResponseEntity<String> deleteProfile(Authentication authentication) {
        String email = authentication.getName(); // ✅
        seekerProfileService.deleteProfileByEmail(email);
        return ResponseEntity.ok("Profile deleted successfully");
    }
}
