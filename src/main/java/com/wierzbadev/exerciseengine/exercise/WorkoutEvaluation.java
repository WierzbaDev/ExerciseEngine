package com.wierzbadev.exerciseengine.exercise;

import com.wierzbadev.exerciseengine.exercise.domain.*;
import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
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

        trainingPlan.apply(decision, exercise);

        return decision;
    }

}
