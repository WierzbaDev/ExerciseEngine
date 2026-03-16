package com.wierzbadev.exerciseengine.training.domain.session.vo;

public record DayIndex(int day) {

    public DayIndex {
        if (day < 0 || day > 7) {
            throw new IllegalArgumentException("Invalid day index");
        }
    }
}
