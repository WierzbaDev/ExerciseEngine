package com.wierzbadev.exerciseengine.identity.domain.exception.username;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class InvalidLengthUsernameException extends DomainException {
    public InvalidLengthUsernameException() {
        super("");
    }
}
