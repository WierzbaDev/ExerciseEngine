package com.wierzbadev.exerciseengine.training.domain.plan;

import java.util.Optional;

public interface TrainingPlanRepository {

    Optional<TrainingPlan> findTrainingPlanByUserId(Long userId);
    void saveTrainingPlan(TrainingPlan trainingPlan);
}
