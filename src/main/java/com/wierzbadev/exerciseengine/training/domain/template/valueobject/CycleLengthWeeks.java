package com.wierzbadev.exerciseengine.training.domain.template.valueobject;

import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionException;

public record CycleLengthWeeks(int value) {

    public CycleLengthWeeks {
        if (value < 1) {
            throw new SessionException(SessionError.CYCLE_LENGTH_TOO_LOW);
        }
    }
}
