package com.wierzbadev.exerciseengine.training.application.workout;

public record ExerciseView(
        Long id,
        String name,
        double load,
        int reps
) {
}
