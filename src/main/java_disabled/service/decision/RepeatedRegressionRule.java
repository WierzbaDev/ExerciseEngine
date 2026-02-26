package com.wierzbadev.exerciseengine.service.decision;

import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.model.ExerciseSession;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.service.DecisionRule;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(5)
public class RepeatedRegressionRule implements DecisionRule {
    @Override
    public boolean matches(DecisionContext ctx) {
        return ctx.history().lastSessions().size() >= 2 &&
                ctx.history().lastSessions().stream()
                        .allMatch(this::failedToMeetMinimum);
    }

    private boolean failedToMeetMinimum(ExerciseSession session) {
        return session.sets().stream()
                .anyMatch(s -> s.rpe() > 9.0);
    }

    @Override
    public ProgressionDecision decide(DecisionContext ctx) {
        return ProgressionDecision.LOCAL_REGRESSION;
    }
}
