package com.wierzbadev.exerciseengine.training.domain.progression;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProgressionEngine {
    private final List<DecisionRule> rules;

    public ProgressionDecision decide(DecisionContext context) {
        for (DecisionRule rule : rules) {
            Optional<ProgressionDecision> result = rule.evaluate(context);
            if (result.isPresent()) {
                return result.get();
            }
        }

        return ProgressionDecision.MAINTAIN;
    }
}
