package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.regression.RegressionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.regression.RegressionException;

public record RegressionRatio(double value) {
    public RegressionRatio {
        if (value < 0.0 || value > 1.0) {
            throw new RegressionException(RegressionError.REGRESSION_RATIO_INVALID_RANGE);
        }
    }

    public boolean isHigh() {
        return value > 0.4;
    }
}
