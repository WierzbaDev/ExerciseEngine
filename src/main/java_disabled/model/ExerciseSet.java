package com.wierzbadev.exerciseengine.model;

import com.wierzbadev.exerciseengine.training.domain.FailureType;

public record ExerciseSet(
        double weight,
        int reps,
        double rpe,
        boolean failed,
        FailureType failureType
) {
}
