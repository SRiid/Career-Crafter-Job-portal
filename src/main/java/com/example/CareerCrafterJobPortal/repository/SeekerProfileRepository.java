package com.example.CareerCrafterJobPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CareerCrafterJobPortal.entity.SeekerProfile;
import com.example.CareerCrafterJobPortal.entity.User;

import java.util.Optional;

public interface SeekerProfileRepository extends JpaRepository<SeekerProfile, Long> {

	Optional<SeekerProfile> findByUser(User user);
}