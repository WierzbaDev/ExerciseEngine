package com.wierzbadev.exerciseengine.training.domain.rule;

import com.wierzbadev.exerciseengine.training.domain.progression.ProgressionEngine;
import com.wierzbadev.exerciseengine.training.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ProgressionRuleTest {

    @Test
    void shouldReturnFirstMatchingRule() {
        DecisionRule rule1 = ctx -> Optional.empty();
        DecisionRule rule2 = ctx -> Optional.of(
                ProgressionDecision.DELOAD
        );

        ProgressionEngine engine = new ProgressionEngine(List.of(rule1, rule2));

        ProgressionDecision decision = engine.decide(null);

        assertEquals(ProgressionDecision.DELOAD, decision);
    }
}