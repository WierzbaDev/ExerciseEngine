package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.TrainingPlanEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface SpringJpaTrainingPlan extends JpaRepository<TrainingPlanEntity, Long> {

    @EntityGraph(attributePaths = "exercises")
    Optional<TrainingPlanEntity> findFirstByKeycloakIdOrderByIdDesc(String keycloakId);

    Optional<TrainingPlanEntity> findByActiveAndKeycloakId(boolean active, String keycloakId);

    void deleteByKeycloakId(String keycloakId);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
    UPDATE TrainingPlanEntity t
    SET t.active = false
    WHERE t.keycloakId = :keycloakId AND t.active = true
""")
    void deactivateAll(String keycloakId);
}
