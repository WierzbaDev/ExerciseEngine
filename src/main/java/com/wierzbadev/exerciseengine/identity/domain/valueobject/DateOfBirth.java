package com.wierzbadev.exerciseengine.identity.domain.valueobject;

import java.time.LocalDate;

public record DateOfBirth(LocalDate value) {

    public DateOfBirth {
        if (value == null) {
            throw new NullPointerException("value is null");
        }

        if (value.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("value is before now");
        }

        if (value.isAfter(LocalDate.now().minusYears(16))) {
            throw new IllegalArgumentException("value is after 16 years");
        }
    }

    public boolean isEqual(DateOfBirth other) {
        return value.equals(other.value);
    }
}
