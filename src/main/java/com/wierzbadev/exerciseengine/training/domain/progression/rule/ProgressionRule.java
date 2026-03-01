package com.wierzbadev.exerciseengine.training.domain.progression.rule;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(7)
public class ProgressionRule implements DecisionRule {
    @Override
    public Optional<ProgressionDecision> evaluate(DecisionContext ctx) {
        System.out.println("ProgressionRule reached");

        boolean completedPlannedLoad =
                ctx.currentSession().sets().stream()
                        .allMatch(s ->
                                s.weight().getWeight() >=
                                ctx.exercise().getLoad().getWeight());

        System.out.println("completedPlannedLoad: " + completedPlannedLoad);
        System.out.println("comfortable: " + ctx.currentSession().isComfortable(8.0));
        System.out.println("exercise load: " + ctx.exercise().getLoad().getWeight());

        ctx.currentSession().sets().forEach(s ->
                System.out.println("set weight: " + s.weight().getWeight())
        );

        if (completedPlannedLoad && ctx.currentSession().isComfortable(8.0)) {
            return Optional.of(ProgressionDecision.INCREASE);
        }

        return Optional.empty();
    }
}
