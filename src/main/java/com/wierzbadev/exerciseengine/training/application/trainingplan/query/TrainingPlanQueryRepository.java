package com.wierzbadev.exerciseengine.training.application.trainingplan.query;

import com.wierzbadev.exerciseengine.training.application.trainingplan.view.TrainingPlanView;

public interface TrainingPlanQueryRepository {
    TrainingPlanView findByKeycloakId(String keycloakId);
}
