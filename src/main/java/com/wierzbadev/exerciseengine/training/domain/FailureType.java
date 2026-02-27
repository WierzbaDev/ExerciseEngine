package com.wierzbadev.exerciseengine.training.domain;

public enum FailureType {
    NONE,
    TECHNICAL,
    STRENGTH,
    PAIN;

    public boolean isSafetyRelated() {
        return this == TECHNICAL || this == PAIN;
    }
}
