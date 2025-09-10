package com.example.CareerCrafterJobPortal.service;

import com.example.CareerCrafterJobPortal.entity.Resume;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.exception.ApiException;
import com.example.CareerCrafterJobPortal.repository.ResumeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final FileStorageService fileStorageService;

    public ResumeService(ResumeRepository resumeRepository, FileStorageService fileStorageService) {
        this.resumeRepository = resumeRepository;
        this.fileStorageService = fileStorageService;
    }

    public Resume uploadResume(MultipartFile file, User user) {
        if (!"SEEKER".equalsIgnoreCase(user.getRole())) throw new ApiException("Only seekers can upload resumes");
        String path = fileStorageService.store(file);
        Optional<Resume> existing = resumeRepository.findByUser(user);
        Resume r = existing.orElse(new Resume());
        r.setFileName(file.getOriginalFilename());
        r.setFilePath(path);
        r.setUser(user);
        return resumeRepository.save(r);
    }

    public Resume getMyResume(User user) {
        return resumeRepository.findByUser(user).orElseThrow(() -> new ApiException("Resume not found"));
    }

    public void deleteMyResume(User user) {
        resumeRepository.findByUser(user).ifPresent(resumeRepository::delete);
    }
}
