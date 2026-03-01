package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionException;

public record SessionPerWeek(int value) {

    public SessionPerWeek {
        if (value < 0 || value > 7) {
            throw new SessionException(SessionError.INVALID_DAYS_RANGE);
        }
    }
}
