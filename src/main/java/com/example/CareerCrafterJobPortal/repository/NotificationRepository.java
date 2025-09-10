package com.example.CareerCrafterJobPortal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.CareerCrafterJobPortal.entity.Notification;
import com.example.CareerCrafterJobPortal.entity.User;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserOrderByCreatedAtDesc(User user);
}