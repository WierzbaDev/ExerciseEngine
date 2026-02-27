package com.wierzbadev.exerciseengine.training.domain;

import com.wierzbadev.exerciseengine.training.domain.valueobject.RegressionRatio;
import com.wierzbadev.exerciseengine.training.domain.valueobject.Rpe;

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
