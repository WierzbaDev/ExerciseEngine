package com.wierzbadev.exerciseengine.service.impl;

import com.wierzbadev.exerciseengine.model.DecisionContext;
import com.wierzbadev.exerciseengine.model.ProgressionDecision;
import com.wierzbadev.exerciseengine.service.DecisionRule;
import org.springframework.stereotype.Component;

@Component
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
