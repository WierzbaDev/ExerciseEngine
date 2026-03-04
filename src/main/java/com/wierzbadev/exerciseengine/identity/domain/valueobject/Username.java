package com.wierzbadev.exerciseengine.identity.domain.valueobject;

import com.wierzbadev.exerciseengine.identity.domain.exception.username.EmptyValueUsernameException;
import com.wierzbadev.exerciseengine.identity.domain.exception.username.InvalidLengthUsernameException;

public record Username(String value) {
    public Username {
        if (value == null || value.isBlank()) {
            throw new EmptyValueUsernameException();
        }

        if (value.length() < 2) {
            throw new InvalidLengthUsernameException();
        }
    }

    public boolean areEquals(Username other) {
        return value.equals(other.value);
    }
}
