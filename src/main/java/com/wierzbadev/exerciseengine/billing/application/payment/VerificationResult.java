package com.wierzbadev.exerciseengine.billing.application.payment;

public record VerificationResult(
        boolean valid,
        Long expiryTimeMillis,
        Integer paymentState,
        String transactionId
) {
}
