package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.UserWorkoutScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringUserWorkoutScheduleRepository extends JpaRepository<UserWorkoutScheduleEntity, Long> {
    Optional<UserWorkoutScheduleEntity> findByKeycloakId(String keycloakId);

    boolean existsByKeycloakId(String keycloakId);

    void deleteByKeycloakId(String keycloakId);
}
