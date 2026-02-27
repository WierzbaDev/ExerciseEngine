package com.wierzbadev.exerciseengine.service;

import com.wierzbadev.exerciseengine.model.Exercise;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.TrainingPlan;

public interface ProgressionApplier {
    boolean supports(ProgressionDecision decision);
    TrainingPlan apply(
            TrainingPlan currentPlan,
            Exercise exercise
    );
}
