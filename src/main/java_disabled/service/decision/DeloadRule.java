package com.wierzbadev.exerciseengine.service.decision;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.service.DecisionRule;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class DeloadRule implements DecisionRule {
    @Override
    public boolean matches(DecisionContext ctx) {
        return ctx.workoutContext().regressionRatio() >= 0.4 &&
                ctx.workoutContext().averageWorkoutRpe() >= 8.5;
    }

    @Override
    public ProgressionDecision decide(DecisionContext ctx) {
        return ProgressionDecision.DELOAD;
    }
}
