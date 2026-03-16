package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.domain.session.WorkoutStatus;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.WorkoutSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringWorkoutSessionRepository extends JpaRepository<WorkoutSessionEntity, Long> {
    Optional<WorkoutSessionEntity> findByKeycloakIdAndStatus(String keycloakId, WorkoutStatus status);
}
