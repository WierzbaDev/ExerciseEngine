package com.wierzbadev.exerciseengine.training.domain.shared.valueobject;

public record Rpe(double value) {
    public Rpe {
        if (value < 0 || value > 10) {
            throw new IllegalArgumentException("value must be between 0 and 10");
        }
    }

    public boolean isHigh() {
        return value > 8.5;
    }
}
