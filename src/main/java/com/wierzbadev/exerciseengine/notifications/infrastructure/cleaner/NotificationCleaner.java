package com.wierzbadev.exerciseengine.notifications.infrastructure.cleaner;

import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import com.wierzbadev.exerciseengine.notifications.infrastructure.persistence.repository.SpringNotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationCleaner implements UserDataCleaner {

    private final SpringNotificationRepository repository;

    @Override
    public void deleteByKeycloakId(String keycloakId) {
        repository.deleteByKeycloakId(keycloakId);
        log.info("Deleted notifications for keycloak id {}", keycloakId);
    }
}
