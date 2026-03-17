package com.wierzbadev.exerciseengine.terms.infrastructure.cleaner;

import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import com.wierzbadev.exerciseengine.terms.infrastructure.persistence.repository.SpringTermsAcceptanceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class TermsCleaner implements UserDataCleaner {

    private final SpringTermsAcceptanceRepository repository;

    @Override
    @Transactional
    public void deleteByKeycloakId(String keycloakId) {
        repository.deleteByKeycloakId(keycloakId);
        log.info("Deleted terms for keycloak id {}", keycloakId);
    }
}
