package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.application.payment.VerificationResult;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.common.config.metrics.PaymentMetrics;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AppleStoreVerifier implements VerificationProvider {

    private final PaymentMetrics metrics;
    private final RestTemplate restTemplate = new RestTemplate();

    private static final String PRODUCTION_URL = "https://buy.itunes.apple.com/verifyReceipt";
    private static final String SANDBOX_URL = "https://sandbox.itunes.apple.com/verifyReceipt";

    @Value("${apple.shared-secret}")
    private String SHARED_SECRET;

    @Override
    public VerificationResult verify(String receipt, String productId) {

        try {
            return metrics.measureAppleVerification(() -> {

                AppleResponse response = callApple(receipt, PRODUCTION_URL);

                if (response.getStatus() == 21007) {
                    response = callApple(receipt, SANDBOX_URL);
                }

                if (response.getStatus() != 0) {
                    metrics.appleFailed();
                    return new VerificationResult(false, null, null, null);
                }

                AppleReceiptInfo latest = findLatest(response, productId);

                if (latest == null) {
                    metrics.appleFailed();
                    return new VerificationResult(false, null, null, null);
                }

                long expires = Long.parseLong(latest.getExpiresDateMs());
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
                        latest.getOriginalTransactionId()
                );
            });

        } catch (Exception e) {
            metrics.appleFailed();
            return new VerificationResult(false, null, null, null);
        }
    }

    private AppleResponse callApple(String receipt, String url) {

        Map<String, Object> body = new HashMap<>();
        body.put("receipt-data", receipt);
        body.put("password", SHARED_SECRET);

        return restTemplate.postForObject(url, body, AppleResponse.class);
    }

    private AppleReceiptInfo findLatest(AppleResponse response, String productId) {

        if (response.getLatestReceiptInfo() == null) return null;

        return response.getLatestReceiptInfo().stream()
                .filter(r -> productId.equals(r.getProductId()))
                .max(Comparator.comparingLong(r -> Long.parseLong(r.getExpiresDateMs())))
                .orElse(null);
    }
}
