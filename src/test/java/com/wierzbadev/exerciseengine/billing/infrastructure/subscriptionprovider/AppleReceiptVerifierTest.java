package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AppleReceiptVerifierTest {

    @Mock
    private RestTemplate restTemplate;

    @Test
    void shouldReturnLatestActivePurchaseFromReceipt() {
        AppleReceiptVerifier verifier = new AppleReceiptVerifier(restTemplate);
        ReflectionTestUtils.setField(verifier, "SHARED_SECRET", "secret");

        AppleReceiptResponse response = new AppleReceiptResponse();
        response.setStatus(0);
        response.setLatest_receipt_info(List.of(
                receipt("premium_monthly", Instant.now().plusSeconds(1800).toEpochMilli(), "tx-1"),
                receipt("premium_yearly", Instant.now().plusSeconds(7200).toEpochMilli(), "tx-2")
        ));

        when(restTemplate.exchange(
                eq("https://buy.itunes.apple.com/verifyReceipt"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(AppleReceiptResponse.class)
        )).thenReturn(ResponseEntity.ok(response));

        AppleRestoredPurchase result = verifier.verifyReceipt("receipt-data");

        assertTrue(result.valid());
        assertEquals("premium_yearly", result.productId());
        assertEquals("tx-2", result.originalTransactionId());
        assertEquals(1, result.paymentState());
    }

    @Test
    void shouldRetryInSandboxWhenAppleReturnsSandboxStatus() {
        AppleReceiptVerifier verifier = new AppleReceiptVerifier(restTemplate);
        ReflectionTestUtils.setField(verifier, "SHARED_SECRET", "secret");

        AppleReceiptResponse prodResponse = new AppleReceiptResponse();
        prodResponse.setStatus(21007);

        AppleReceiptResponse sandboxResponse = new AppleReceiptResponse();
        sandboxResponse.setStatus(0);
        sandboxResponse.setLatest_receipt_info(List.of(
                receipt("premium_yearly", Instant.now().plusSeconds(3600).toEpochMilli(), "sandbox-tx")
        ));

        when(restTemplate.exchange(
                eq("https://buy.itunes.apple.com/verifyReceipt"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(AppleReceiptResponse.class)
        )).thenReturn(ResponseEntity.ok(prodResponse));

        when(restTemplate.exchange(
                eq("https://sandbox.itunes.apple.com/verifyReceipt"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(AppleReceiptResponse.class)
        )).thenReturn(ResponseEntity.ok(sandboxResponse));

        AppleRestoredPurchase result = verifier.verifyReceipt("receipt-data");

        assertTrue(result.valid());
        assertEquals("sandbox-tx", result.originalTransactionId());
    }

    @Test
    void shouldReturnInvalidWhenReceiptHasNoActiveSubscription() {
        AppleReceiptVerifier verifier = new AppleReceiptVerifier(restTemplate);
        ReflectionTestUtils.setField(verifier, "SHARED_SECRET", "secret");

        AppleReceiptResponse response = new AppleReceiptResponse();
        response.setStatus(0);
        response.setLatest_receipt_info(List.of(
                receipt("premium_monthly", Instant.now().minusSeconds(60).toEpochMilli(), "expired-tx")
        ));

        when(restTemplate.exchange(
                eq("https://buy.itunes.apple.com/verifyReceipt"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(AppleReceiptResponse.class)
        )).thenReturn(ResponseEntity.ok(response));

        AppleRestoredPurchase result = verifier.verifyReceipt("receipt-data");

        assertFalse(result.valid());
    }

    private AppleReceiptResponse.LatestReceiptInfo receipt(String productId, long expiresAtMillis, String transactionId) {
        AppleReceiptResponse.LatestReceiptInfo receipt = new AppleReceiptResponse.LatestReceiptInfo();
        receipt.setProduct_id(productId);
        receipt.setExpires_date_ms(String.valueOf(expiresAtMillis));
        receipt.setOriginal_transaction_id(transactionId);
        return receipt;
    }
}
