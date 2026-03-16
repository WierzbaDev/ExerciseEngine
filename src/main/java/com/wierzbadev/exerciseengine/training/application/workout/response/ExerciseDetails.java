package com.wierzbadev.exerciseengine.training.application.workout.response;

public record ExerciseDetails(
        String name,
        int sets,
        int expectedReps,
        double expectedLoad
) {
}
