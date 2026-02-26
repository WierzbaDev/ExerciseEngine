package com.wierzbadev.exerciseengine.exercise.domain;

import com.wierzbadev.exerciseengine.exercise.domain.valueobject.RegressionRatio;
import com.wierzbadev.exerciseengine.exercise.domain.valueobject.Rpe;

public record WorkoutContext(
        int weekInBlock,
        int blockLength,
        Rpe averageWorkoutRpe,
        RegressionRatio regressionRatio
) {
    public boolean isHighFatigue() {
        return averageWorkoutRpe.isHigh() && regressionRatio().isHigh();
    }
}
