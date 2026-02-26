package com.wierzbadev.exerciseengine.service.decision;

import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.FailureType;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.service.DecisionRule;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class SafetyRule implements DecisionRule {
    @Override
    public boolean matches(DecisionContext ctx) {
        return ctx.currentSession().sets().stream()
                .anyMatch(s -> s.failed() &&
                        (s.failureType() == FailureType.PAIN
                        || s.failureType() == FailureType.TECHNICAL));
    }

    @Override
    public ProgressionDecision decide(DecisionContext ctx) {
        return ProgressionDecision.CHANGE_EXERCISE;
    }
}
