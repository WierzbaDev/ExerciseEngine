package com.wierzbadev.exerciseengine.identity.domain.exception.birthday;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class DateOfBirthFutureException extends DomainException {
    public DateOfBirthFutureException() {
        super("Date of birth cannot be in the future");
    }
}
