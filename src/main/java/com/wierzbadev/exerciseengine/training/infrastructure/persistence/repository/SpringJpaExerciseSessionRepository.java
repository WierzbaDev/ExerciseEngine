package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SpringJpaExerciseSessionRepository extends JpaRepository<ExerciseSessionEntity, Long> {
    List<ExerciseSessionEntity> findTop5ByExerciseStateIdOrderByPerformedAtDesc(Long exerciseStateId);

    @Query("""
    select count(es)
    from ExerciseSessionEntity  es
    join ExerciseStateEntity s on s.id = es.exerciseStateId
    join TrainingPlanEntity tp on tp.id = s.trainingPlan.id
    where tp.keycloakId = :keycloakId
            and tp.id = :planId
            and es.performedAt >= :start
            and es.performedAt < :end
    """)
    int countByTodaySessions(String keycloakId, Long planId, LocalDateTime start, LocalDateTime end);
}
