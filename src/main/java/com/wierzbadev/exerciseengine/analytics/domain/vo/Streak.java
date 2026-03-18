package com.wierzbadev.exerciseengine.analytics.domain.vo;

public record Streak(int value) {

    public Streak {
        if (value < 0) {
            throw new IllegalArgumentException("Streak cannot be negative");
        }
    }

    public static Streak zero() {
        return new Streak(0);
    }

    public Streak nextDay() {
        return new Streak(value + 1);
    }

    public Streak reset() {
        return new Streak(1);
    }
}
