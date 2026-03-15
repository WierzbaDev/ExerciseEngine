package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.common.config.metrics.PaymentMetrics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AppleStoreVerifier implements VerificationProvider {

    private final PaymentMetrics metrics;

    @Override
    public boolean verify(String receiptId) {

        try {
            boolean valid = metrics.measureAppleVerification(() -> callAppleApi(receiptId));

            if (valid) {
                metrics.appleSuccess();
            } else {
                metrics.appleFailed();
            }

        } catch (Exception e) {
            metrics.appleFailed();
            throw new RuntimeException(e);
        }

        return false;
    }

    private boolean callAppleApi(String receiptId) {
        return true;
    }
}
