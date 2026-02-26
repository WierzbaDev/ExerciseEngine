package com.wierzbadev.exerciseengine.model;

import com.wierzbadev.exerciseengine.exercise.domain.FailureType;

public record ExerciseSet(
        double weight,
        int reps,
        double rpe,
        boolean failed,
        FailureType failureType
) {
}
