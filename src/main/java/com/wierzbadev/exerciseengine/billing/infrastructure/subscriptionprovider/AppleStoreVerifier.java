package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.application.payment.VerificationResult;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.common.config.metrics.PaymentMetrics;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class AppleStoreVerifier implements VerificationProvider {

    private final PaymentMetrics metrics;
    private final AppleJwsVerifier jwsVerifier;

    private static final String EXPECTED_BUNDLE_ID = "com.wierzbadev.liftpilot";

    @Override
    public VerificationResult verify(String signedTransaction, String expectedProductId) {

        try {
            return metrics.measureAppleVerification(() -> {

                AppleJwsPayload payload = jwsVerifier.verifyAndDecode(signedTransaction);

                // bundleId check
                if (!EXPECTED_BUNDLE_ID.equals(payload.getBundleId())) {
                    log.warn("Invalid bundleId: {}", payload.getBundleId());
                    metrics.appleFailed();
                    return new VerificationResult(false, null, null, null);
                }

                // productId check
                if (!expectedProductId.equals(payload.getProductId())) {
                    log.warn("Product mismatch: {}", payload.getProductId());
                    metrics.appleFailed();
                    return new VerificationResult(false, null, null, null);
                }

                long expires = payload.getExpiresDate();
                boolean active = expires > System.currentTimeMillis();

                if (active) {
                    metrics.appleSuccess();
                } else {
                    metrics.appleFailed();
                }

                return new VerificationResult(
                        active,
                        expires,
                        null,
                        payload.getOriginalTransactionId()
                );
            });

        } catch (Exception e) {
            log.error("Apple verification failed", e);
            metrics.appleFailed();
            return new VerificationResult(false, null, null, null);
        }
    }
}