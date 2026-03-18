package com.wierzbadev.exerciseengine.notifications.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.notifications.infrastructure.entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringNotificationRepository extends JpaRepository<NotificationEntity, Long> {
    void deleteByKeycloakId(String keycloakId);
}
