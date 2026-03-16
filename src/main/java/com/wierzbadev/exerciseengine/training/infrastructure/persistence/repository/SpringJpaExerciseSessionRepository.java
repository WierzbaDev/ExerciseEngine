package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringJpaExerciseSessionRepository extends JpaRepository<ExerciseSessionEntity, Long> {
    List<ExerciseSessionEntity> findTop5ByExerciseStateIdOrderByPerformedAtDesc(Long exerciseStateId);

    int countDistinctByWorkoutSession_Id(Long workoutSessionId);
}
