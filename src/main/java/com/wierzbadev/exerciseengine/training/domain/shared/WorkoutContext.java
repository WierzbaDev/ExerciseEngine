package com.wierzbadev.exerciseengine.training.domain.shared;

import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.RegressionRatio;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Rpe;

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
