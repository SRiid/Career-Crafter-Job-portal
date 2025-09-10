package com.example.CareerCrafterJobPortal.service;

import com.example.CareerCrafterJobPortal.entity.Job;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.exception.ApiException;
import com.example.CareerCrafterJobPortal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    public JobService(JobRepository jobRepository) { this.jobRepository = jobRepository; }

    public Job createJob(Job job, User employer) {
        if (!"EMPLOYER".equalsIgnoreCase(employer.getRole())) throw new ApiException("Only employers can create jobs");
        job.setEmployer(employer);
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() { return jobRepository.findAll(); }

    public List<Job> getJobsByEmployer(User employer) { return jobRepository.findByEmployer(employer); }

    public Job getById(Long id) { return jobRepository.findById(id).orElseThrow(() -> new ApiException("Job not found")); }

    public Job updateJob(Long id, Job updated, User employer) {
        Job job = getById(id);
        if (!job.getEmployer().getId().equals(employer.getId())) throw new ApiException("Not allowed");
        job.setTitle(updated.getTitle());
        job.setDescription(updated.getDescription());
        job.setLocation(updated.getLocation());
        job.setSkillsRequired(updated.getSkillsRequired());
        job.setSalary(updated.getSalary());
        return jobRepository.save(job);
    }

    public void deleteJob(Long id, User employer) {
        Job job = getById(id);
        if (!job.getEmployer().getId().equals(employer.getId())) throw new ApiException("Not allowed");
        jobRepository.delete(job);
    }
}
