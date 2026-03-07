package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import org.springframework.stereotype.Component;

@Component
public class AppleStoreVerifier implements VerificationProvider {
    @Override
    public boolean verify(String receiptId) {
        return false;
    }
}
