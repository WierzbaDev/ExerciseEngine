package com.wierzbadev.exerciseengine.notifications.infrastructure.mapper;

import com.wierzbadev.exerciseengine.notifications.domain.Notification;
import com.wierzbadev.exerciseengine.notifications.infrastructure.entity.NotificationEntity;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public NotificationEntity toEntity(Notification d) {
        NotificationEntity entity = new NotificationEntity();

        entity.setId(d.getId());
        entity.setKeycloakId(d.getKeycloakId());
        entity.setTitle(d.getTitle());
        entity.setMessage(d.getMessage());
        entity.setRead(d.isRead());
        entity.setCreatedAt(d.getCreatedAt());

        return  entity;
    }
}
