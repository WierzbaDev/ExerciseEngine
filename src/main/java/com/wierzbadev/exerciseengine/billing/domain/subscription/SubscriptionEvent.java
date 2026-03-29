package com.wierzbadev.exerciseengine.billing.domain.subscription;

import java.time.Instant;

public record SubscriptionEvent(
   String productId,
   String purchaseToken,
   SubscriptionEventType type,
   Integer paymentState,
   Instant expiryAt
) {}
