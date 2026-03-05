package com.wierzbadev.exerciseengine.notifications.application.service;

import com.wierzbadev.exerciseengine.notifications.domain.Notification;
import com.wierzbadev.exerciseengine.notifications.domain.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repository;

    public void create(String keycloakId, String title, String message) {
        Notification notification = Notification.create(
                keycloakId,
                title,
                message
        );

        repository.save(notification);
    }
}
