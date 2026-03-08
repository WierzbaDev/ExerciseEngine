package com.wierzbadev.exerciseengine.training.domain.session;

import java.util.Optional;

public interface WorkoutSessionRepository {
    void save(WorkoutSession session);
    Optional<WorkoutSession> findActiveByUserId(String keycloakId);
}
