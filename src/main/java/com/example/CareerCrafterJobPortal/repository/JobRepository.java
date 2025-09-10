package com.example.CareerCrafterJobPortal.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CareerCrafterJobPortal.entity.Job;
import com.example.CareerCrafterJobPortal.entity.User;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByEmployer(User employer);
}