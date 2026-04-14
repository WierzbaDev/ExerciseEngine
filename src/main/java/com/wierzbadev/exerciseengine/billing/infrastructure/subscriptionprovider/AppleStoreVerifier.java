package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.apple.itunes.storekit.verification.SignedDataVerifier;
import com.wierzbadev.exerciseengine.billing.application.payment.VerificationRequest;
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
    private final SignedDataVerifier verifier;

    private static final String EXPECTED_BUNDLE_ID = "com.wierzbadev.liftpilot";

    @Override
    public VerificationResult verify(VerificationRequest request) {

        try {
            return metrics.measureAppleVerification(() -> {

                var transaction = verifier.verifyAndDecodeTransaction(request.purchaseToken());

                // bundleId check
                if (!EXPECTED_BUNDLE_ID.equals(transaction.getBundleId())) {
                    log.warn("Invalid bundleId: {}", transaction.getBundleId());
                    metrics.appleFailed();
                    return new VerificationResult(false, null, null, null);
                }

                // productId check
                if (!request.productId().equals(transaction.getProductId())) {
                    log.warn("Product mismatch: {}", transaction.getProductId());
                    metrics.appleFailed();
                    return new VerificationResult(false, null, null, null);
                }

                long expires = transaction.getExpiresDate();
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
                        transaction.getOriginalTransactionId()
                );
            });

        } catch (Exception e) {
            log.error("Apple verification failed", e);
            metrics.appleFailed();
            return new VerificationResult(false, null, null, null);
        }
    }
}