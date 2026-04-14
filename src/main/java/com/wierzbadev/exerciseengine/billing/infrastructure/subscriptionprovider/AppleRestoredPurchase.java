package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

public record AppleRestoredPurchase(
        boolean valid,
        String productId,
        String originalTransactionId,
        Long expiryTimeMillis,
        Integer paymentState
) {
    public static AppleRestoredPurchase invalid() {
        return new AppleRestoredPurchase(false, null, null, null, null);
    }
}
