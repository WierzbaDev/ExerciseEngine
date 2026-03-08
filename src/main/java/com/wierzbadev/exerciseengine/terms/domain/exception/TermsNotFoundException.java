package com.wierzbadev.exerciseengine.terms.domain.exception;

import com.wierzbadev.exerciseengine.common.exception.DomainException;

public class TermsNotFoundException extends DomainException {
    public TermsNotFoundException(String message) {
        super(message);
    }
}
