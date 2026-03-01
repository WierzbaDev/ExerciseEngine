package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

public record SessionDurationRange(int minMinutes, int maxMinutes) {

    public SessionDurationRange {
        if (minMinutes < 0 || maxMinutes < 0) {
            throw new IllegalArgumentException();
        }

        if (minMinutes > maxMinutes) {
            throw new IllegalArgumentException();
        }
    }
}
