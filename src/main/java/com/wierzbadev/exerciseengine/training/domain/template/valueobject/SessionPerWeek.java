package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

public record SessionPerWeek(int value) {

    public SessionPerWeek {
        if (value < 0 || value > 7) {
            throw new IllegalArgumentException();
        }
    }
}
