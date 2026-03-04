package com.wierzbadev.exerciseengine.identity.domain.exception.userId;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class EmptyUserIdException extends DomainException {
    public EmptyUserIdException() {
        super("UserId is empty");
    }
}
