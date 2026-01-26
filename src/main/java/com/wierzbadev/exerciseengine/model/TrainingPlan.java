package com.wierzbadev.exerciseengine.model;

import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class TrainingPlan {
    private final List<Exercise> exercises;

    public void applyIncrease(Exercise exercise) {
        exercise.increase();
    }

    public void applyRegression(Exercise exercise) {
        exercise.regress();
    }

    public void applyDeload(double volumeReduction) {
        exercises.forEach(Exercise::regress); // MVP
    }
}
