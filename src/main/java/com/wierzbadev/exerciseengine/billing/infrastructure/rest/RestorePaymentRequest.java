package com.wierzbadev.exerciseengine.billing.infrastructure.rest;

import jakarta.validation.constraints.NotBlank;

public record RestorePaymentRequest(
        @NotBlank(message = "Receipt must not be empty")
        String receipt
) {
}
