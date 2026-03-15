package com.wierzbadev.exerciseengine.training.application.preview;

public interface WorkoutPreviewQueryRepository {

    TrainingPlanPreviewResponse findByKeycloakId(String keycloakId);
}
