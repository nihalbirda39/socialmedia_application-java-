package com.example.social.notification.service;

import com.example.social.notification.model.Notification;
import com.example.social.notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public List<Notification> getNotificationsForUser(String username) {
        return notificationRepository.findAll().stream().filter(n -> n.getUsername().equals(username)).toList();
    }

    public Notification createNotification(Notification notification) {
        return notificationRepository.save(notification);
    }
}
