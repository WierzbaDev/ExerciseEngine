package com.wierzbadev.exerciseengine.exercise.domain;

import com.wierzbadev.exerciseengine.exercise.domain.decision.ProgressionDecision;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class TrainingPlan {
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
}
