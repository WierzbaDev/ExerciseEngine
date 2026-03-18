package com.wierzbadev.exerciseengine.common.application;

import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeleteUserDataUseCase {

    private final List<UserDataCleaner> cleaners;

    @Transactional
    public void execute(String keycloakId) {
        log.info("Deleting user data for keycloak {}", keycloakId);
        cleaners.forEach(c -> c.deleteByKeycloakId(keycloakId));
    }
}
