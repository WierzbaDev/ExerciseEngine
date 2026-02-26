package com.wierzbadev.exerciseengine.service;

import com.wierzbadev.exerciseengine.exercise.domain.decision.DecisionContext;
import com.wierzbadev.exerciseengine.exercise.domain.TrainingPlan;
import com.wierzbadev.exerciseengine.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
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
        DecisionResult decision = engine.decide(context);

        log.info("""
                [PROGRESS DECISION]
                Exercise {},
                Decision {},
                Rule {},
                Reason {}
                """,
                exercise.getName(),
                decision.decision(),
                decision.nameRule(),
                decision.reason()
                );

        return appliers.stream()
                .filter(a -> a.supports(decision.decision()))
                .findFirst()
                .orElseThrow()
                .apply(plan, exercise);
    }
}
