package com.example.CareerCrafterJobPortal.controller;

import com.example.CareerCrafterJobPortal.entity.Application;
import com.example.CareerCrafterJobPortal.entity.Job;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.exception.ApiException;
import com.example.CareerCrafterJobPortal.repository.JobRepository;
import com.example.CareerCrafterJobPortal.repository.UserRepository;
import com.example.CareerCrafterJobPortal.service.ApplicationService;
import com.example.CareerCrafterJobPortal.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final NotificationService notificationService;

    public ApplicationController(ApplicationService applicationService, UserRepository userRepository,
                                 JobRepository jobRepository, NotificationService notificationService) {
        this.applicationService = applicationService;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.notificationService = notificationService;
    }

    @PreAuthorize("hasRole('SEEKER')")
    @PostMapping("/apply/{jobId}")
    public ResponseEntity<Application> apply(@PathVariable Long jobId, Authentication auth) {
        User seeker = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        Application app = applicationService.applyToJob(jobId, seeker);

        // auto notify employer
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ApiException("Job not found"));
        notificationService.create(job.getEmployer(), "New application for: " + job.getTitle());

        return ResponseEntity.status(201).body(app);
    }

    @PreAuthorize("hasRole('SEEKER')")
    @GetMapping("/me")
    public ResponseEntity<List<Application>> myApps(Authentication auth) {
        User seeker = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        return ResponseEntity.ok(applicationService.getMyApplications(seeker));
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>> applicantsForJob(@PathVariable Long jobId, Authentication auth) {
        User employer = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        return ResponseEntity.ok(applicationService.getApplicationsForJob(jobId, employer));
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @PutMapping("/{id}/status")
    public ResponseEntity<Application> updateStatus(@PathVariable Long id, @RequestBody String status, Authentication auth) {
        User employer = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        Application updated = applicationService.updateApplicationStatus(id, status, employer);
        // notify seeker
        notificationService.create(updated.getSeeker(), "Your application status: " + status);
        return ResponseEntity.ok(updated);
    }
}
