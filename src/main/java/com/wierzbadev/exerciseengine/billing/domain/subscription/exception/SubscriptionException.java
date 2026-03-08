package com.wierzbadev.exerciseengine.billing.domain.subscription.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SubscriptionException extends RuntimeException {
    private final SubscriptionError error;
}
