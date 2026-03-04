package com.wierzbadev.exerciseengine.identity.domain.valueobject;

import com.wierzbadev.exerciseengine.identity.domain.exception.birthday.DateOfBirthFutureException;
import com.wierzbadev.exerciseengine.identity.domain.exception.birthday.InvalidDateOfBirth;
import com.wierzbadev.exerciseengine.identity.domain.exception.birthday.UserTooYoungException;

import java.time.LocalDate;

public record DateOfBirth(LocalDate value) {

    public DateOfBirth {
        if (value == null) {
            throw new InvalidDateOfBirth();
        }

        if (value.isAfter(LocalDate.now())) {
            throw new DateOfBirthFutureException();
        }

        if (value.isAfter(LocalDate.now().minusYears(16))) {
            throw new UserTooYoungException();
        }
    }

    public boolean isEqual(DateOfBirth other) {
        return value.equals(other.value);
    }
}
