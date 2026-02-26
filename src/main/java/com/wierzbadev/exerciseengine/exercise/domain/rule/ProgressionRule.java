package com.wierzbadev.exerciseengine.exercise.domain.rule;

import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;

import java.util.Optional;

public class ProgressionRule implements DecisionRule {
    @Override
    public Optional<ProgressionDecision> evaluate(DecisionContext ctx) {

        if (ctx.currentSession().isComfortable(8.0)) {
            return Optional.of(ProgressionDecision.INCREASE);
        }

        return Optional.empty();
    }
}
