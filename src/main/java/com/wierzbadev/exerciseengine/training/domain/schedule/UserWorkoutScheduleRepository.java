package com.wierzbadev.exerciseengine.training.domain.schedule;

import java.util.Optional;

public interface UserWorkoutScheduleRepository {
    void save(UserWorkoutSchedule schedule);
    Optional<UserWorkoutSchedule> findByKeycloakId(String keycloakId);
    boolean existsByKeycloakId(String keycloakId);
}
