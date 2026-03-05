package com.wierzbadev.exerciseengine.identity.infrastructure.rest.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ChangeDateOfBirthRequest(
        @NotNull(message = "Date of birth must not be null")
        LocalDate dateOfBirth
) {
}
