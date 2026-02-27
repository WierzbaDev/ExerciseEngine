package com.wierzbadev.exerciseengine.training.domain.session;

import com.wierzbadev.exerciseengine.training.domain.shared.FailureType;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Rpe;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;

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
