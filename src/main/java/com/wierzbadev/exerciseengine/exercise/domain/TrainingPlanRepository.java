package com.wierzbadev.exerciseengine.exercise.domain;

import java.util.Optional;

public interface TrainingPlanRepository {

    Optional<TrainingPlan> findTrainingPlanByUserId(Long userId);
    void saveTrainingPlan(TrainingPlan trainingPlan);
}
