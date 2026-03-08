package com.wierzbadev.exerciseengine.billing.domain.payment;

public interface VerificationProvider {
    boolean verify(String receiptId);
}
