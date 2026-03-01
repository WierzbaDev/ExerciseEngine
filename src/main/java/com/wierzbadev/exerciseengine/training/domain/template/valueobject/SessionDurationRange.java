package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionException;

public record SessionDurationRange(int minMinutes, int maxMinutes) {

    public SessionDurationRange {
        if (minMinutes < 0 || maxMinutes < 0) {
            throw new SessionException(SessionError.INVALID_MINUTES_RANGE);
        }

        if (minMinutes > maxMinutes) {
            throw new SessionException(SessionError.MIN_MINUTES_HIGH_THAN_MAX);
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
