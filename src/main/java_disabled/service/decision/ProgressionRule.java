package com.wierzbadev.exerciseengine.service.decision;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.service.DecisionRule;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(10)
public class ProgressionRule implements DecisionRule {
    @Override
    public boolean matches(DecisionContext ctx) {
        return ctx.currentSession().sets().stream()
                .allMatch(s -> s.rpe() <= 8.0 && !s.failed());
    }

    @Override
    public ProgressionDecision decide(DecisionContext ctx) {
        return ProgressionDecision.INCREASE;
    }
}
