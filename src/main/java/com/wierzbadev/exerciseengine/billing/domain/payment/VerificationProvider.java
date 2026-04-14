package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.billing.application.payment.VerificationRequest;
import com.wierzbadev.exerciseengine.billing.application.payment.VerificationResult;

public interface VerificationProvider {
    VerificationResult verify(VerificationRequest request);
}
