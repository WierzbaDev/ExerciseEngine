package com.wierzbadev.exerciseengine.training.application.workout.response;

import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;

public record DecisionResponse(
        Long exerciseId,
        ProgressionDecision decision
) {
}
