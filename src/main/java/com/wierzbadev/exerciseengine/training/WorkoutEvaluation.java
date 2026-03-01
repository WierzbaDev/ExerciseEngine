package com.wierzbadev.exerciseengine.training;

import com.wierzbadev.exerciseengine.training.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import com.wierzbadev.exerciseengine.training.domain.plan.TrainingPlan;
import com.wierzbadev.exerciseengine.training.domain.progression.ProgressionEngine;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseHistory;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.shared.WorkoutContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WorkoutEvaluation {
    private final ProgressionEngine engine;

    public ProgressionDecision evaluate(
        TrainingPlan trainingPlan,
        Exercise exercise,
        ExerciseSession currentSession,
        ExerciseHistory history,
        WorkoutContext workoutContext
    ) {
        DecisionContext context = new DecisionContext(
                exercise,
                currentSession,
                history,
                workoutContext
        );

        ProgressionDecision decision = engine.decide(context);

        //trainingPlan.apply(decision, exercise);

        trainingPlan.completeSession(
                exercise,
                currentSession,
                decision
        );

        return decision;
    }

}
