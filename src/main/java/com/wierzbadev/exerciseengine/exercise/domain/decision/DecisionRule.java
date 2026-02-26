package com.wierzbadev.exerciseengine.exercise.domain.decision;

import java.util.Optional;

public interface DecisionRule {
    Optional<ProgressionDecision> evaluate(DecisionContext ctx);

    default String explain(DecisionContext ctx) {
        return "Rule matched";
    }
}
