package com.wierzbadev.exerciseengine.training.domain.progression.rule;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(1)
public class SafetyRule implements DecisionRule {
    @Override
    public Optional<ProgressionDecision> evaluate(DecisionContext ctx) {
        if (ctx.currentSession().hasSafetyFailure()) {
            return Optional.of(ProgressionDecision.CHANGE_EXERCISE);
        }
        return Optional.empty();
    }
}
