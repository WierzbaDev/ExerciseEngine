package com.wierzbadev.exerciseengine.exercise.domain;

import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Reps;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Rpe;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Weight;

public record ExerciseSet(
        Weight weight,
        Reps reps,
        Rpe rpe,
        boolean failed,
        FailureType failureType
) {

    public boolean isComfortable(double threshold) {
        return rpe.value() <= threshold && !failed;
    }

    public boolean hasNearMaxEffort() {
        return rpe.value() > 9.0;
    }

    public boolean isSafetyFailed() {
        return failed && failureType.isSafetyRelated();
    }
}
