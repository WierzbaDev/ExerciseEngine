package com.wierzbadev.exerciseengine.terms.domain.valueobject;

import java.util.UUID;

public record TermsId(UUID value) {

    public static TermsId newId() {
        return new TermsId(UUID.randomUUID());
    }

    public static TermsId of(UUID value) {
        return new TermsId(value);
    }
}
