package com.wierzbadev.exerciseengine.notifications.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.notifications.domain.Notification;
import com.wierzbadev.exerciseengine.notifications.domain.NotificationRepository;
import com.wierzbadev.exerciseengine.notifications.infrastructure.mapper.NotificationMapper;
import com.wierzbadev.exerciseengine.notifications.infrastructure.persistence.repository.SpringNotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class JpaNotificationRepository implements NotificationRepository {

    private final SpringNotificationRepository repository;
    private final NotificationMapper mapper;

    @Override
    public void save(Notification notification) {
        repository.save(mapper.toEntity(notification));
    }
}
