package com.wierzbadev.exerciseengine.service;

import com.wierzbadev.exerciseengine.model.DecisionContext;
import com.wierzbadev.exerciseengine.model.ProgressionDecision;

public interface DecisionRule {
    boolean matches(DecisionContext ctx);
    ProgressionDecision decide(DecisionContext ctx);
}
