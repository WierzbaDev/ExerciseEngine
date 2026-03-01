package com.wierzbadev.exerciseengine.training.domain.progression.rule;

import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.DecisionRule;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@Order(3)
public class FatigueEscalationRule implements DecisionRule {

    @Override
    public Optional<ProgressionDecision> evaluate(DecisionContext ctx) {

        List<ExerciseSession> sessions = ctx.history().lastSessions();

        if (sessions.size() < 3) return Optional.empty();

        double rpe1 = avgRpe(sessions.get(0));
        double rpe2 = avgRpe(sessions.get(1));
        double rpe3 = avgRpe(sessions.get(2));

        boolean risingFatigue =
                rpe1 > rpe2 && rpe2 > rpe3;

        if (risingFatigue && rpe1 > 8.5) {
            return Optional.of(ProgressionDecision.LOCAL_REGRESSION);
        }

        return Optional.empty();
    }

    private double avgRpe(ExerciseSession session) {
        return session.sets().stream()
                .mapToDouble(s -> s.rpe().value())
                .average()
                .orElse(0.0);
    }
}
