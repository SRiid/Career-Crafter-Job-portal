package com.example.CareerCrafterJobPortal.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CareerCrafterJobPortal.entity.Resume;
import com.example.CareerCrafterJobPortal.entity.User;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

	Optional<Resume> findByUser(User user);
}