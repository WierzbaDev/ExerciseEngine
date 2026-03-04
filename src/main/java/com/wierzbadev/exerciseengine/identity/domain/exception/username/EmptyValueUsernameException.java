package com.wierzbadev.exerciseengine.identity.domain.exception.username;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class EmptyValueUsernameException extends DomainException {
    public EmptyValueUsernameException() {
        super("Username is empty");
    }
}
