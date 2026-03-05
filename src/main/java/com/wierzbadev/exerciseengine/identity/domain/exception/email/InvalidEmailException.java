package com.wierzbadev.exerciseengine.identity.domain.exception.email;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class InvalidEmailException extends DomainException {
    public InvalidEmailException(String invalidEmail) {
        super("Invalid email format: " + invalidEmail);
    }
}
