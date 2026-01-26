package com.wierzbadev.exerciseengine.service;

import com.wierzbadev.exerciseengine.model.DecisionContext;
import com.wierzbadev.exerciseengine.model.Exercise;
import com.wierzbadev.exerciseengine.model.ProgressionDecision;
import com.wierzbadev.exerciseengine.model.TrainingPlan;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkoutEvaluation {

    private final ProgressionEngine engine;
    private final List<ProgressionApplier> appliers;

    public TrainingPlan evaluateExercise(
            DecisionContext context,
            TrainingPlan plan,
            Exercise exercise
    ) {
        ProgressionDecision decision = engine.decide(context);

        return appliers.stream()
                .filter(a -> a.supports(decision))
                .findFirst()
                .orElseThrow()
                .apply(plan, exercise);
    }
}
