package com.wierzbadev.exerciseengine.model;

import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;

public record DecisionResult(
        ProgressionDecision decision,
        String nameRule,
        String reason
) {
}
