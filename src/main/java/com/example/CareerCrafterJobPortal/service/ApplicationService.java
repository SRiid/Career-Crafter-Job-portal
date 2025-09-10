package com.example.CareerCrafterJobPortal.service;

import com.example.CareerCrafterJobPortal.entity.Application;
import com.example.CareerCrafterJobPortal.entity.Job;
import com.example.CareerCrafterJobPortal.entity.SeekerProfile;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.exception.ApiException;
import com.example.CareerCrafterJobPortal.repository.ApplicationRepository;
import com.example.CareerCrafterJobPortal.repository.JobRepository;
import com.example.CareerCrafterJobPortal.repository.SeekerProfileRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final SeekerProfileRepository seekerProfileRepository;
    private final MailService mailService;

    public ApplicationService(ApplicationRepository applicationRepository, JobRepository jobRepository,
			SeekerProfileRepository seekerProfileRepository, MailService mailService) {
		super();
		this.applicationRepository = applicationRepository;
		this.jobRepository = jobRepository;
		this.seekerProfileRepository = seekerProfileRepository;
		this.mailService = mailService;
	}

	

	public Application applyToJob(Long jobId, User seeker) {
        if (!"SEEKER".equalsIgnoreCase(seeker.getRole())) throw new ApiException("Only seekers can apply");
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ApiException("Job not found"));
        SeekerProfile seekerProfile = seekerProfileRepository.findByUser(seeker)
                .orElseThrow(() -> new RuntimeException("Seeker profile not found"));

        Application app = new Application();
        app.setJob(job);
        app.setSeeker(seeker);
        app.setSeekerProfile(seekerProfile);
        app.setStatus("APPLIED");
        Application savedApp = applicationRepository.save(app);

        // Send notification email
        mailService.sendSimpleMessage(
                seeker.getEmail(),
                "Application Submitted",
                "You successfully applied to job: " + job.getTitle()
        );

        return savedApp;
	}

    public List<Application> getMyApplications(User seeker) { return applicationRepository.findBySeeker(seeker); }

    public List<Application> getApplicationsForJob(Long jobId, User employer) {
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ApiException("Job not found"));
        if (!job.getEmployer().getId().equals(employer.getId())) throw new ApiException("Not allowed");
        return applicationRepository.findByJob(job);
    }

    public Application updateApplicationStatus(Long appId, String status, User employer) {
        Application app = applicationRepository.findById(appId).orElseThrow(() -> new ApiException("Application not found"));
        if (!app.getJob().getEmployer().getId().equals(employer.getId())) throw new ApiException("Not allowed");
        app.setStatus(status);
        return applicationRepository.save(app);
    }
}
