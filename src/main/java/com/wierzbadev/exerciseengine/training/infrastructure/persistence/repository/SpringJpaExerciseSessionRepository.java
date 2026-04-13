package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface SpringJpaExerciseSessionRepository extends JpaRepository<ExerciseSessionEntity, Long> {
    List<ExerciseSessionEntity> findTop5ByExerciseStateIdOrderByPerformedAtDesc(Long exerciseStateId);

    int countDistinctByWorkoutSession_Id(Long workoutSessionId);

    @Query("""
    select distinct es.exerciseStateId
    from ExerciseSessionEntity es
    where es.workoutSession.id = :sessionId
    """)
    Set<Long> findDistinctExerciseIds(Long sessionId);
}
