package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

public record RegressionRatio(double value) {
    public RegressionRatio {
        if (value < 0.0 || value > 1.0) {
            throw new IllegalArgumentException();
        }
    }

    public boolean isHigh() {
        return value > 0.4;
    }
}
