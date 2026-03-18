package com.wierzbadev.exerciseengine.training.domain.session;

import com.wierzbadev.exerciseengine.training.domain.schedule.WeeklyProgressDto;

import java.util.Optional;

public interface WorkoutSessionRepository {
    WorkoutSession save(WorkoutSession session);
    Optional<WorkoutSession> findActiveSessionByKeycloakId(String keycloakId);
    WeeklyProgressDto getWeeklyProgressByKeycloakId(String keycloakId);
}
