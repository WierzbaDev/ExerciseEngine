package com.wierzbadev.exerciseengine.model;

public record ExerciseSet(
        double weight,
        int reps,
        double rpe,
        boolean failed,
        FailureType failureType
) {
}
