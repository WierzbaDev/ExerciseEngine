package com.wierzbadev.exerciseengine.billing.application.payment;

public record VerificationRequest(
        String receipt,
        String purchaseToken,
        String productId
) {
}
