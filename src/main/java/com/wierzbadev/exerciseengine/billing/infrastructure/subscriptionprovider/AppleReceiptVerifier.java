package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.application.payment.VerificationRequest;
import com.wierzbadev.exerciseengine.billing.application.payment.VerificationResult;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class AppleReceiptVerifier implements VerificationProvider {

    private final RestTemplate restTemplate;

    private static final String VERIFY_URL_PROD = "https://buy.itunes.apple.com/verifyReceipt";
    private static final String VERIFY_URL_SANDBOX = "https://sandbox.itunes.apple.com/verifyReceipt";

    @Value("${apple.shared-secret}")
    private String SHARED_SECRET;

    @Override
    public VerificationResult verify(VerificationRequest request) {
        var result = verifyReceipt(request.receipt());

        if (!result.valid()) {
            return new VerificationResult(false, null, null, null);
        }

        if (request.productId() != null && !request.productId().equals(result.productId())) {
            log.warn("Apple receipt product mismatch expected={} actual={}", request.productId(), result.productId());
            return new VerificationResult(false, null, null, null);
        }

        return new VerificationResult(
                true,
                result.expiryTimeMillis(),
                result.paymentState(),
                result.originalTransactionId()
        );
    }

    public AppleRestoredPurchase verifyReceipt(String receipt) {
        try {
            if (receipt == null || receipt.isBlank()) {
                return AppleRestoredPurchase.invalid();
            }

            Map<String, Object> body = new HashMap<>();
            body.put("receipt-data", receipt);
            body.put("password", SHARED_SECRET);

            AppleReceiptResponse response = post(VERIFY_URL_PROD, body);

            if (response != null && response.getStatus() == 21007) {
                response = post(VERIFY_URL_SANDBOX, body);
            }

            if (response == null || response.getStatus() != 0) {
                log.warn("Apple status={}", response != null ? response.getStatus() : null);
                return AppleRestoredPurchase.invalid();
            }

            return pickLatestActivePurchase(response.getLatest_receipt_info())
                    .map(this::toRestoredPurchase)
                    .orElseGet(AppleRestoredPurchase::invalid);
        } catch (Exception e) {
            log.error("Apple receipt verification failed", e);
            return AppleRestoredPurchase.invalid();
        }
    }

    private AppleReceiptResponse post(String url, Map<String, Object> body) {

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<AppleReceiptResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                AppleReceiptResponse.class
        );

        return response.getBody();
    }

    private Optional<AppleReceiptResponse.LatestReceiptInfo> pickLatestActivePurchase(
            List<AppleReceiptResponse.LatestReceiptInfo> receipts
    ) {
        if (receipts == null || receipts.isEmpty()) {
            return Optional.empty();
        }

        long now = System.currentTimeMillis();

        return receipts.stream()
                .filter(receipt -> receipt.getExpires_date_ms() != null)
                .filter(receipt -> Long.parseLong(receipt.getExpires_date_ms()) > now)
                .max(Comparator.comparingLong(receipt -> Long.parseLong(receipt.getExpires_date_ms())));
    }

    private AppleRestoredPurchase toRestoredPurchase(AppleReceiptResponse.LatestReceiptInfo receipt) {
        return new AppleRestoredPurchase(
                true,
                receipt.getProduct_id(),
                receipt.getOriginal_transaction_id(),
                Long.parseLong(receipt.getExpires_date_ms()),
                1
        );
    }
}
