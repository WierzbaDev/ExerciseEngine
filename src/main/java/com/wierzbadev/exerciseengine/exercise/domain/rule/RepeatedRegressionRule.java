package com.wierzbadev.exerciseengine.exercise.domain.rule;

import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(2)
public class RepeatedRegressionRule implements DecisionRule {

    @Override
    public Optional<ProgressionDecision> evaluate(DecisionContext ctx) {
        if (ctx.history().hasRepeatedHighFatigue()) {
            return Optional.of(ProgressionDecision.LOCAL_REGRESSION);
        }
        return Optional.empty();
    }
}
