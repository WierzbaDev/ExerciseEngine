package com.wierzbadev.exerciseengine.analytics.infrastructure.cleaner;

import com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository.SpringExerciseStatRepository;
import com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository.SpringUserStatsRepository;
import com.wierzbadev.exerciseengine.common.shared.UserDataCleaner;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Slf4j
public class AnalyticsCleaner implements UserDataCleaner {

    private final SpringExerciseStatRepository statRepository;
    private final SpringUserStatsRepository userStatsRepository;


    @Override
    @Transactional
    public void deleteByKeycloakId(String keycloakId) {
        statRepository.deleteByKeycloakId(keycloakId);
        userStatsRepository.deleteByKeycloakId(keycloakId);

        log.info("Deleted statistics for keycloak id {}", keycloakId);
    }
}
