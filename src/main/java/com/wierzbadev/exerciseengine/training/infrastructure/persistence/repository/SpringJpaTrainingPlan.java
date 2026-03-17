package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringJpaTrainingPlan extends JpaRepository<TrainingPlanEntity, Long> {

    @EntityGraph(attributePaths = "exercises")
    Optional<TrainingPlanEntity> findFirstByKeycloakIdOrderByIdDesc(String keycloakId);

    Optional<TrainingPlanEntity> findByActiveAndKeycloakId(boolean active, String keycloakId);

    void deleteByKeycloakId(String keycloakId);
}
