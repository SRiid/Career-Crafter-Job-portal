package com.example.CareerCrafterJobPortal.service;

import com.example.CareerCrafterJobPortal.entity.SeekerProfile;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.repository.SeekerProfileRepository;
import com.example.CareerCrafterJobPortal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SeekerProfileService {

    private final SeekerProfileRepository profileRepository;
    private final UserRepository userRepository;

    public SeekerProfileService(SeekerProfileRepository profileRepository, UserRepository userRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
    }

    // ✅ Create or Update profile (using email)
    public SeekerProfile createOrUpdateProfile(String email, SeekerProfile profile) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return profileRepository.findByUser(user)
                .map(existing -> {
                    existing.setFullName(profile.getFullName());
                    existing.setPhone(profile.getPhone());
                    existing.setSkills(profile.getSkills());
                    existing.setResumeLink(profile.getResumeLink());
                    return profileRepository.save(existing);
                })
                .orElseGet(() -> {
                    profile.setUser(user);
                    return profileRepository.save(profile);
                });
    }

    // ✅ Get profile by email
    public Optional<SeekerProfile> getProfileByEmail(String email) {
        return userRepository.findByEmail(email)
                .flatMap(profileRepository::findByUser);
    }

    // ✅ Delete profile by email
    public void deleteProfileByEmail(String email) {
        userRepository.findByEmail(email).ifPresent(user -> {
            profileRepository.findByUser(user).ifPresent(profileRepository::delete);
        });
    }
}
