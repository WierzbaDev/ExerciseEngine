package com.wierzbadev.exerciseengine.model;

public record WorkoutContext(
        int weekInBlock,
        int blockLength,
        double averageWorkoutRpe,
        double regressionRatio
) {
}
