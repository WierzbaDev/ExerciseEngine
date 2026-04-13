package com.wierzbadev.exerciseengine.billing.application.port;

import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionStatus;

import java.time.Instant;

public record SubscriptionDto(
        SubscriptionStatus status,
        String productId,
        Instant expiryDate,
        int trialLimit,
        int trialUsed,
        Instant trialEnd
) {
}
