package com.wierzbadev.exerciseengine.exercise.application;

public record ExerciseView(
        Long id,
        String name,
        double load,
        int reps
) {
}
