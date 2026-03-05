package com.wierzbadev.exerciseengine.identity.infrastructure.rest.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CompleteProfileRequest(
        @NotBlank(message = "Username must not be empty")
        @Size(min = 2, max = 100)
        String username,

        @NotNull(message = "Birthday must not be null")
        LocalDate dateOfBirth
) {
}
