package com.wierzbadev.exerciseengine.exercise.infrastructure;

import com.wierzbadev.exerciseengine.exercise.infrastructure.entity.ExerciseEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringJpaExerciseSessionRepository extends JpaRepository<@NonNull ExerciseEntity, @NonNull Long> {
}
