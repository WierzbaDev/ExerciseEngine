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

    public boolean overlaps(SessionDurationRange other) {
        return this.minMinutes <= other.maxMinutes
                && other.minMinutes >= this.maxMinutes;
    }

    public boolean fullyFitsWithin(SessionDurationRange other) {
        return this.minMinutes >= other.minMinutes
                && this.maxMinutes <= other.maxMinutes;
    }
}
