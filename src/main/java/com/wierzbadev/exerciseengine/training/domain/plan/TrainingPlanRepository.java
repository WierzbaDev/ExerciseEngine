package com.wierzbadev.exerciseengine.training.domain.plan;

import java.util.Optional;

public interface TrainingPlanRepository {

    Optional<TrainingPlan> findTrainingPlanByUserId(String keycloakId);
    TrainingPlan saveTrainingPlan(TrainingPlan trainingPlan);
    Optional<TrainingPlan> findActiveByKeycloakId(String keycloakId);
    void deactivateAll(String keycloakId);
}
