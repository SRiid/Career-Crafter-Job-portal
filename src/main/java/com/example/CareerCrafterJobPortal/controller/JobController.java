package com.example.CareerCrafterJobPortal.controller;

import com.example.CareerCrafterJobPortal.entity.Job;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.exception.ApiException;
import com.example.CareerCrafterJobPortal.repository.UserRepository;
import com.example.CareerCrafterJobPortal.service.JobService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;
    private final UserRepository userRepository;

    public JobController(JobService jobService, UserRepository userRepository) {
        this.jobService = jobService; this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @PostMapping
    public ResponseEntity<Job> createJob(@RequestBody Job job, Authentication auth) {
        User employer = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        Job created = jobService.createJob(job, employer);
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Job>> allJobs() { return ResponseEntity.ok(jobService.getAllJobs()); }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJob(@PathVariable Long id) { return ResponseEntity.ok(jobService.getById(id)); }

    @PreAuthorize("hasRole('EMPLOYER')")
    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable Long id, @RequestBody Job job, Authentication auth) {
        User employer = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        return ResponseEntity.ok(jobService.updateJob(id, job, employer));
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> deleteJob(@PathVariable Long id, Authentication auth) {
        User employer = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        jobService.deleteJob(id, employer);
        return ResponseEntity.ok(Map.of("message", "Job deleted"));
    }

    @PreAuthorize("hasRole('EMPLOYER')")
    @GetMapping("/my")
    public ResponseEntity<List<Job>> myJobs(Authentication auth) {
        User employer = userRepository.findByEmail(auth.getName()).orElseThrow(() -> new ApiException("User not found"));
        return ResponseEntity.ok(jobService.getJobsByEmployer(employer));
    }
}
