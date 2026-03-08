package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.common.config.metrics.PaymentMetrics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GooglePlayVerifier implements VerificationProvider {

    private final PaymentMetrics metrics;

    @Override
    public boolean verify(String receiptId) {
        try {
            boolean valid = metrics.measureGoogleVerification(() -> callGoogleApi(receiptId));

            if (valid) {
                metrics.googleSuccess();
            } else {
                metrics.googleFailed();
            }

            return valid;
        } catch (Exception e) {
            metrics.googleFailed();
            throw new RuntimeException(e);
        }
    }

    private boolean callGoogleApi(String receiptId) {
        return true;
    }
}
