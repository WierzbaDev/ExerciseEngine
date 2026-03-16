package com.wierzbadev.exerciseengine.training.application.workout.response;

public record ExerciseDetails(
        Long id,
        String name,
        int sets,
        int expectedReps,
        double expectedLoad
) {
}
