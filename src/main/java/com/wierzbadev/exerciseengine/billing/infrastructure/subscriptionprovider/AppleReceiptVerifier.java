package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.wierzbadev.exerciseengine.billing.application.payment.VerificationResult;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class AppleReceiptVerifier implements VerificationProvider {

    private final RestTemplate restTemplate;

    private static final String VERIFY_URL_PROD = "https://buy.itunes.apple.com/verifyReceipt";
    private static final String VERIFY_URL_SANDBOX = "https://sandbox.itunes.apple.com/verifyReceipt";

    private static final String SHARED_SECRET = "YOUR_SHARED_SECRET";

    @Override
    public VerificationResult verify(String receiptData, String expectedProductId) {

        try {
            Map<String, Object> body = new HashMap<>();
            body.put("receipt-data", receiptData);
            body.put("password", SHARED_SECRET);

            AppleReceiptResponse response = post(VERIFY_URL_PROD, body);

            if (response.getStatus() == 21007) {
                response = post(VERIFY_URL_SANDBOX, body);
            }

            if (response.getStatus() != 0) {
                log.warn("Apple status={}", response.getStatus());
                return new VerificationResult(false, null, null, null);
            }

            return response.getLatest_receipt_info().stream()
                    .filter(t -> expectedProductId.equals(t.getProduct_id()))
                    .max(Comparator.comparingLong(t -> Long.parseLong(t.getExpires_date_ms())))
                    .map(t -> {
                        long expires = Long.parseLong(t.getExpires_date_ms());
                        boolean active = expires > System.currentTimeMillis();

                        return new VerificationResult(
                                active,
                                expires,
                                null,
                                t.getOriginal_transaction_id()
                        );
                    })
                    .orElse(new VerificationResult(false, null, null, null));

        } catch (Exception e) {
            log.error("Apple receipt verification failed", e);
            return new VerificationResult(false, null, null, null);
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
}