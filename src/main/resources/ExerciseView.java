package com.wierzbadev.exerciseengine.training.application;

public record ExerciseView(
        Long id,
        String name,
        double weight,
        int reps
) {
}
