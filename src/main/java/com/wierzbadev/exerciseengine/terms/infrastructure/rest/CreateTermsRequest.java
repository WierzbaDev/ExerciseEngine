package com.wierzbadev.exerciseengine.terms.infrastructure.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateTermsRequest(
        @NotNull(message = "Version must not be null")
        int version,

        @NotBlank(message = "content must not be blank")
        String content
) {
}
