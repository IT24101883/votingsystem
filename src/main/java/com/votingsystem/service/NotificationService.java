package com.votingsystem.service;

import com.votingsystem.entity.Notification;
import com.votingsystem.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) { this.notificationRepository = notificationRepository; }

    public Notification create(Notification notification) { return notificationRepository.save(notification); }

    public List<Notification> getAll() { return notificationRepository.findAll(); }

    public Optional<Notification> getById(Integer id) { return notificationRepository.findById(id); }

    public Notification update(Notification notification) { return notificationRepository.save(notification); }

    public void delete(Integer id) { notificationRepository.deleteById(id); }

    public List<Notification> getByUser(Integer userId) { return notificationRepository.findByUserUserId(userId); }
}

