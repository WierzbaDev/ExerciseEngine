package com.wierzbadev.exerciseengine.billing.infrastructure.rest;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PaymentVerificationRequest(
        @NotNull(message = "Provider must not be null")
        Provider provider,

        @NotBlank(message = "Product id must not be empty")
        String productId,

        @NotBlank(message = "provider transaction id must not be empty")
        String providerTransactionId
) {
}
