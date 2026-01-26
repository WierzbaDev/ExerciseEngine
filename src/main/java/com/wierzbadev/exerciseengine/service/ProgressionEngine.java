package com.wierzbadev.exerciseengine.service;

import com.wierzbadev.exerciseengine.model.DecisionContext;
import com.wierzbadev.exerciseengine.model.ProgressionDecision;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProgressionEngine {
    private final List<DecisionRule> rules;

    ProgressionDecision decide(DecisionContext context) {
        return rules.stream()
                .filter(rule -> rule.matches(context))
                .findFirst()
                .map(c -> c.decide(context))
                .orElse(ProgressionDecision.MAINTAIN);
    }
}
