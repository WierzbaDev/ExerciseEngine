package com.wierzbadev.exerciseengine.identity.domain.valueobject;

public record Username(String value) {
    public Username {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("value is null or blank");
        }

        if (value.length() < 2) {
            throw new IllegalArgumentException("value is less than 2 characters");
        }
    }

    public boolean areEquals(Username other) {
        return value.equals(other.value);
    }
}
