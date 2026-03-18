package com.wierzbadev.exerciseengine.identity.infrastructure.cleaner;

import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import com.wierzbadev.exerciseengine.identity.infrastructure.config.KeycloakUserService;
import com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository.SpringOutboxUserEvent;
import com.wierzbadev.exerciseengine.identity.infrastructure.persistence.repository.SpringUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class IdentityCleaner implements UserDataCleaner {

    private final SpringOutboxUserEvent outboxUserEvent;
    private final SpringUserRepository userRepository;
    private final KeycloakUserService keycloakUserService;


    @Override
    public void deleteByKeycloakId(String keycloakId) {
        log.info("Delete users for keycloak {}", keycloakId);
        userRepository.deleteByKeycloakId(keycloakId);
        outboxUserEvent.deleteByKeycloakId(keycloakId);
        keycloakUserService.deleteUser(keycloakId);
    }
}
