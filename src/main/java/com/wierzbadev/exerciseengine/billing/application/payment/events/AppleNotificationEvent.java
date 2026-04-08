package com.wierzbadev.exerciseengine.billing.application.payment.events;

import java.time.Instant;

public record AppleNotificationEvent(
        AppleNotificationType type,
        String originalTransactionId,
        String productId,
        Instant expiresAt
) {
}
