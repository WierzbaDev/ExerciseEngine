package com.wierzbadev.exerciseengine.training.domain.session;

import java.util.Optional;

public interface WorkoutSessionRepository {
    WorkoutSession save(WorkoutSession session);
    Optional<WorkoutSession> findActiveSessionByKeycloakId(String keycloakId);
}
