package com.wierzbadev.exerciseengine.training.application.workout;

public record SetInput(
        double weight,
        int reps,
        double rpe,
        boolean failed,
        String failureType
) {
}
