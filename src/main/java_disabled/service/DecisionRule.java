package com.wierzbadev.exerciseengine.service;

import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;

public interface DecisionRule {
    boolean matches(DecisionContext ctx);
    ProgressionDecision decide(DecisionContext ctx);

    default String explain(DecisionContext ctx) {
        return "Rule matched";
    }
}
