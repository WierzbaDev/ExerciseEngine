package com.wierzbadev.exerciseengine.service;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.model.DecisionResult;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgressionEngine {
    private final List<DecisionRule> rules;

    DecisionResult decide(DecisionContext context) {
//        return rules.stream()
//                .filter(rule -> rule.matches(context))
//                .findFirst()
//                .map(c -> c.decide(context))
//                .orElse(ProgressionDecision.MAINTAIN);

        for (DecisionRule rule : rules) {
            if (rule.matches(context)) {
                ProgressionDecision decision = rule.decide(context);

                return new DecisionResult(
                        decision,
                        rule.getClass().getSimpleName(),
                        rule.explain(context)
                );
            }
        }

        return new DecisionResult(
                ProgressionDecision.MAINTAIN,
                "None",
                "No rule matched"
        );
    }
}
