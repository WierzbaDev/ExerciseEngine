package com.wierzbadev.exerciseengine.identity.domain.valueobject;

import com.wierzbadev.exerciseengine.identity.domain.exception.email.InvalidEmailException;
import org.apache.commons.validator.routines.EmailValidator;

import java.util.Objects;

public record Email(String value) {

    private static final EmailValidator VALIDATOR = EmailValidator.getInstance();

    public Email {
        Objects.requireNonNull(value, "email cannot be null");

        value = value.trim().toLowerCase();

        if (!VALIDATOR.isValid(value)) {
            throw new InvalidEmailException(value);
        }
    }
}
