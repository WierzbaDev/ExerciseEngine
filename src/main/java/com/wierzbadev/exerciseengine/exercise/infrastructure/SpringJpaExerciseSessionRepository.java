package com.wierzbadev.exerciseengine.exercise.infrastructure;

import com.wierzbadev.exerciseengine.exercise.infrastructure.entity.ExerciseStateEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringJpaExerciseSessionRepository extends JpaRepository<@NonNull ExerciseStateEntity, @NonNull Long> {
}
