package com.wierzbadev.exerciseengine.common.shared;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

import java.time.Instant;

public class ErrorMessageFactory {
    public static ErrorResponse build(DomainException ex) {
        return new ErrorResponse(
                ex.getClass().getSimpleName(),
                ex.getMessage(),
                Instant.now()
        );
    }
}
