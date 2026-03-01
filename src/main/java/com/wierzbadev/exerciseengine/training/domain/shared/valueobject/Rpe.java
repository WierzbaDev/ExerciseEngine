package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.rpe.RpeError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.rpe.RpeException;

public record Rpe(double value) {
    public Rpe {
        if (value < 0 || value > 10) {
            throw new RpeException(RpeError.RPE_INVALID_RANGE);
        }
    }

    public boolean isHigh() {
        return value > 8.5;
    }
}
