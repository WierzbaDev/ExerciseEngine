package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.services.androidpublisher.AndroidPublisher;
import com.google.api.services.androidpublisher.model.SubscriptionPurchase;
import com.wierzbadev.exerciseengine.billing.application.payment.VerificationRequest;
import com.wierzbadev.exerciseengine.billing.application.payment.VerificationResult;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.common.config.metrics.PaymentMetrics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GooglePlayVerifier implements VerificationProvider {

    private final PaymentMetrics metrics;
    private final AndroidPublisher publisher;

    private final String packageName = "com.wierzbadev.liftpilot";

    @Override
    public VerificationResult verify(VerificationRequest request) {

        try {
            return metrics.measureGoogleVerification(() -> {

                SubscriptionPurchase purchase = publisher.purchases().subscriptions()
                        .get(packageName, request.productId(), request.purchaseToken())
                        .execute();

                boolean valid = purchase.getPaymentState() != null;

                if (valid) {
                    metrics.googleSuccess();
                } else {
                    metrics.googleFailed();
                }

                return new VerificationResult(
                        valid,
                        purchase.getExpiryTimeMillis(),
                        purchase.getPaymentState(),
                        request.purchaseToken()
                );
            });

        } catch (GoogleJsonResponseException e) {

            metrics.googleFailed();

            int status = e.getStatusCode();

            if (status == 400) {
                return new VerificationResult(false, null, null, null);
            }

            if (status == 401 || status == 403) {
                throw new IllegalStateException("Google API misconfigured", e);
            }

            return new VerificationResult(false, null, null, null);

        } catch (Exception e) {

            metrics.googleFailed();

            return new VerificationResult(false, null, null, null);
        }
    }
}
