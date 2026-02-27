package com.wierzbadev.exerciseengine.exercise.infrastructure;

import com.wierzbadev.exerciseengine.exercise.domain.ExerciseSession;
import com.wierzbadev.exerciseengine.exercise.infrastructure.entity.ExerciseSessionEntity;
import com.wierzbadev.exerciseengine.exercise.infrastructure.entity.ExerciseStateEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpringJpaExerciseSessionRepository extends JpaRepository<ExerciseSessionEntity, Long> {
    List<ExerciseSessionEntity> findTop5ByExerciseStateIdOrderByPerformedAtDesc(Long exerciseStateId);
}
