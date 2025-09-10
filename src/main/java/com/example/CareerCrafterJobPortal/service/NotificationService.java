package com.example.CareerCrafterJobPortal.service;

import com.example.CareerCrafterJobPortal.entity.Notification;
import com.example.CareerCrafterJobPortal.entity.User;
import com.example.CareerCrafterJobPortal.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repo;
    public NotificationService(NotificationRepository repo) { this.repo = repo; }

    public Notification create(User user, String message) {
        Notification n = new Notification();
        n.setUser(user);
        n.setMessage(message);
        n.setCreatedAt(LocalDateTime.now());
        n.setReadStatus(false);
        return repo.save(n);
    }

    public List<Notification> getForUser(User user) {
        return repo.findByUserOrderByCreatedAtDesc(user);
    }

    public void markRead(Long id) {
        repo.findById(id).ifPresent(n -> { n.setReadStatus(true); repo.save(n); });
    }
}
