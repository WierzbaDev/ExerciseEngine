package com.wierzbadev.exerciseengine.exercise.domain;

import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Objects;

@Getter
@AllArgsConstructor
public class TrainingPlan {
    private final Long id;
    private final Long userId;
    private final List<Exercise> exercises;

    public void apply(ProgressionDecision decision, Exercise exercise) {

        switch (decision) {

            case INCREASE -> exercise.increase();

            case LOCAL_REGRESSION -> exercise.regress();

            case DELOAD -> exercises.forEach(e -> e.regress(0.1));

            case CHANGE_EXERCISE, MAINTAIN -> {
            }

        }
    }

    public Exercise findExercise(Long exerciseId) {
        return exercises.stream()
                .filter(e -> e.getId().equals(exerciseId))
                .findFirst()
                .orElseThrow();
    }
}
