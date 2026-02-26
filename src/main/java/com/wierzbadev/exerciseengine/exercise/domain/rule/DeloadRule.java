package com.wierzbadev.exerciseengine.exercise.domain.rule;

import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(3)
public class DeloadRule implements DecisionRule {

    @Override
    public Optional<ProgressionDecision> evaluate(DecisionContext ctx) {
        if (ctx.workoutContext().isHighFatigue()) {
            return Optional.of(ProgressionDecision.DELOAD);
        }
        return Optional.empty();
    }
}
