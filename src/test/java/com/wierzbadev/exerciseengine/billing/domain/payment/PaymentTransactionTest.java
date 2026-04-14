package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.UnitTestConfig;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTransactionTest extends UnitTestConfig {

    @Test
    void should_create_payment_transaction() {

        var userId = new UserId("abc");

        PaymentTransaction transaction = PaymentTransaction.create(
                userId,
                Provider.GOOGLE,
                "cda",
                "qwerty"
        );

        assertNotNull(transaction);

        assertNull(transaction.getId());
        assertEquals(userId, transaction.getUserId());
        assertEquals(Provider.GOOGLE, transaction.getProvider());
        assertEquals("cda", transaction.getProductId());
        assertEquals(PaymentStatus.SUCCESS, transaction.getStatus());
        assertEquals("qwerty", transaction.getProviderTransactionId());
        assertNotNull(transaction.getCreatedAt());
    }

    @Test
    void should_restore_from_entity() {

        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var provider = Provider.GOOGLE;
        var productId = "product";
        var status = PaymentStatus.SUCCESS;
        var recipe = "purchaseToken";
        var expiry = Instant.now().plusSeconds(30);
        var createdAt = Instant.now();
        var updatedAt = Instant.now().plusSeconds(10);
        var paymentState = 0;

        PaymentTransaction restored = PaymentTransaction.restore(
                id,
                userId,
                provider,
                productId,
                status,
                recipe,
                expiry,
                paymentState,
                createdAt,
                updatedAt
        );

        assertEquals(id, restored.getId());
        assertEquals(userId, restored.getUserId());
        assertEquals(provider, restored.getProvider());
        assertEquals(productId, restored.getProductId());
        assertEquals(status, restored.getStatus());
        assertEquals(recipe, restored.getProviderTransactionId());
        assertEquals(expiry, restored.getExpiryTime());
        assertEquals(paymentState, restored.getPaymentState());
        assertEquals(createdAt, restored.getCreatedAt());
        assertEquals(updatedAt, restored.getUpdatedAt());
    }
}