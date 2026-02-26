package com.wierzbadev.exerciseengine.exercise.domain;

public enum FailureType {
    NONE,
    TECHNICAL,
    STRENGTH,
    PAIN;

    public boolean isSafetyRelated() {
        return this == TECHNICAL || this == PAIN;
    }
}
