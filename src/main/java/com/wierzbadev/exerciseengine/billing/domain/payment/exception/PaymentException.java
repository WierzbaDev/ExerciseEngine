package com.wierzbadev.exerciseengine.billing.domain.payment.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PaymentException extends RuntimeException {
    private final PaymentError error;
}
