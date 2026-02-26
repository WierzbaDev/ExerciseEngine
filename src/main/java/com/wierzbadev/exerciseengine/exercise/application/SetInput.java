package com.wierzbadev.exerciseengine.exercise.application;

public record SetInput(
        double weight,
        int reps,
        double rpe,
        boolean failed,
        String failureType
) {
}
