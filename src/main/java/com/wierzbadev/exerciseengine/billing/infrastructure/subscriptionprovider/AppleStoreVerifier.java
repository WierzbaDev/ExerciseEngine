package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.application.payment.VerificationResult;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.common.config.metrics.PaymentMetrics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AppleStoreVerifier implements VerificationProvider {

    private final PaymentMetrics metrics;

    @Override
    public VerificationResult verify(String purchaseToken, String productId) {

        try {
            boolean valid = metrics.measureAppleVerification(() -> callAppleApi(purchaseToken));

            if (valid) {
                metrics.appleSuccess();
            } else {
                metrics.appleFailed();
            }

        } catch (Exception e) {
            metrics.appleFailed();
            throw new RuntimeException(e);
        }

        return null;
    }

    private boolean callAppleApi(String receiptId) {
        return true;
    }
}
