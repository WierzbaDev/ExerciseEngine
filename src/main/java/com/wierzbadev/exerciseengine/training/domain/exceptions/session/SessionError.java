package com.wierzbadev.exerciseengine.training.domain.exceptions.session;

public enum SessionError {
    INVALID_DAYS_RANGE,
    INVALID_MINUTES_RANGE,
    MIN_MINUTES_HIGH_THAN_MAX,
    CYCLE_LENGTH_TOO_LOW,
    SESSION_NOT_STARTED,
}
