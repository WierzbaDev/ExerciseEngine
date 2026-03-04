package com.wierzbadev.exerciseengine.identity.domain.valueobject;

import com.wierzbadev.exerciseengine.identity.domain.exception.userId.EmptyUserIdException;

public record UserId(Long value) {
    public UserId {
        if (value == null) {
            throw new EmptyUserIdException();
        }
    }
}
