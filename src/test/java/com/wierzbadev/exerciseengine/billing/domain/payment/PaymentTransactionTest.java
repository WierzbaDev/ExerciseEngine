package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTransactionTest {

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
        assertEquals("qwerty", transaction.getRecipe());
        assertNotNull(transaction.getCreatedAt());
    }

    @Test
    void should_restore_from_entity() {

        var id = "qwe";
        var userId = new UserId("abc");
        var provider = Provider.GOOGLE;
        var productId = "product";
        var status = PaymentStatus.SUCCESS;
        var recipe = "receipt";
        var createdAt = Instant.now();

        PaymentTransaction restored = PaymentTransaction.restore(
                id,
                userId,
                provider,
                productId,
                status,
                recipe,
                createdAt
        );

        assertEquals(id, restored.getId());
        assertEquals(userId, restored.getUserId());
        assertEquals(provider, restored.getProvider());
        assertEquals(productId, restored.getProductId());
        assertEquals(status, restored.getStatus());
        assertEquals(recipe, restored.getRecipe());
        assertEquals(createdAt, restored.getCreatedAt());
    }

    @Test
    void should_update_receipt() {

        var userId = new UserId("abc");

        PaymentTransaction transaction = PaymentTransaction.create(
                userId,
                Provider.GOOGLE,
                "cda",
                "qwerty"
        );

        transaction.updateReceipt("qwe");

        assertEquals("qwe", transaction.getRecipe());
    }
}