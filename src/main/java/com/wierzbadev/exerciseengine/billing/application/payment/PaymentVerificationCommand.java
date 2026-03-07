package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;

public record PaymentVerificationCommand(
        Provider provider,
        String productId,
        String providerTransactionId
) {
}
