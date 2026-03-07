package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;

public record RenewSubscribeCommand(
        Provider provider,
        String productId,
        String providerTransactionId
) {
}
