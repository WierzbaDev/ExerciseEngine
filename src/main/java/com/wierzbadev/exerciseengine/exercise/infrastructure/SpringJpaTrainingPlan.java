package com.wierzbadev.exerciseengine.exercise.infrastructure;

import com.wierzbadev.exerciseengine.exercise.infrastructure.entity.TrainingPlanEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringJpaTrainingPlan extends JpaRepository<@NonNull TrainingPlanEntity, @NonNull Long> {
    Optional<TrainingPlanEntity> findTrainingPlanEntityByUserId(Long userId);
}
