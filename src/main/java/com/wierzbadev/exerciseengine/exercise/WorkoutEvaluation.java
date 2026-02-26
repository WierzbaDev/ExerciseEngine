package com.wierzbadev.exerciseengine.exercise;

import com.wierzbadev.exerciseengine.exercise.domain.*;
import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class WorkoutEvaluation {
    private final ProgressionEngine engine;

    public ProgressionDecision evaluate(
        TrainingPlan trainingPlan,
        Exercise exercise,
        ExerciseSession currentSession,
        ExerciseHistory history,
        WorkoutContext workoutContext,
        UserProfile userProfile
    ) {
        DecisionContext context = new DecisionContext(
                currentSession,
                history,
                workoutContext,
                userProfile
        );

        ProgressionDecision decision = engine.decide(context);

        trainingPlan.apply(decision, exercise);

        return decision;
    }

}
