package com.wierzbadev.exerciseengine.training.application.todayworkout;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TodayWorkoutUseCase {

    private final TodayWorkoutQueryRepository repository;

    @Transactional(readOnly = true)
    public TodayWorkoutResponse execute(String keycloakId) {
        System.out.println("REQUEST KEYCLOAK ID: " + keycloakId);
        return repository.findByKeycloakId(keycloakId);
    }
}
