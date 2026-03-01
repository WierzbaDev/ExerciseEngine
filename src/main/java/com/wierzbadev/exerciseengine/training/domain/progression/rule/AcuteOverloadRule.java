package com.wierzbadev.exerciseengine.training.domain.progression.rule;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(5)
public class AcuteOverloadRule implements DecisionRule {

    @Override
    public Optional<ProgressionDecision> evaluate(DecisionContext ctx) {
        boolean completedPlannedLoad =
                ctx.currentSession().sets().stream()
                        .allMatch(s ->
                                s.weight().getWeight() >=
                                        ctx.exercise().getLoad().getWeight());

        boolean highFatigue =
                ctx.currentSession().sets().stream()
                        .anyMatch(s ->
                                s.failed()
                                        || s.rpe().value() >= 9.5
                        );

        if (completedPlannedLoad && highFatigue) {
            return Optional.of(ProgressionDecision.LOCAL_REGRESSION);
        }

        return Optional.empty();
    }
}
