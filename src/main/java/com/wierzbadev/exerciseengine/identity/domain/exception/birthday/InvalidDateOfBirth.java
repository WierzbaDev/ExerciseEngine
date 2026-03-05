package com.wierzbadev.exerciseengine.identity.domain.exception.birthday;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class InvalidDateOfBirth extends DomainException {
    public InvalidDateOfBirth() {
        super("Invalid date of birth");
    }
}
