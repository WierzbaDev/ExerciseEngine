package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

public record CycleLengthWeeks(int value) {

    public CycleLengthWeeks {
        if (value < 1) {
            throw new IllegalArgumentException();
        }
    }
}
