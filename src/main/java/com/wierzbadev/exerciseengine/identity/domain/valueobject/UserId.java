package com.wierzbadev.exerciseengine.identity.domain.valueobject;

public record UserId(Long value) {
    public UserId {
        if (value == null) {
            throw new IllegalArgumentException("Value must not be null");
        }
    }
}
