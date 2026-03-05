package com.wierzbadev.exerciseengine.identity.domain.exception.birthday;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class UserTooYoungException extends DomainException {
    public UserTooYoungException() {
        super("User must be at least 16 years old");
    }
}
