package com.example.CareerCrafterJobPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CareerCrafterJobPortal.entity.Application;
import com.example.CareerCrafterJobPortal.entity.Job;
import com.example.CareerCrafterJobPortal.entity.User;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findBySeeker(User seeker);
    List<Application> findByJob(Job job);
  //  boolean existsBySeekerAndJob(User seeker, Job job);
}