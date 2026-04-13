package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;

import java.time.Instant;
import java.util.Optional;

public interface PaymentTransactionRepository {
    void save(PaymentTransaction transaction);
    boolean existsByProviderTransactionId(String providerTransactionId);
    Optional<PaymentTransaction> findByUserId(UserId userId);
    Optional<PaymentTransaction> findByProviderTransactionId(String providerTransactionId);
    Optional<PaymentTransaction> findTopByKeycloakIdAndStatusAndExpiryAtAfterOrderByExpiryAtDesc(
            String keycloakId,
            PaymentStatus status,
            Instant now);

    void upsert(String keycloakId,
                String provider,
                String productId,
                String status,
                String providerTransactionId,
                Instant expiryAt,
                Integer paymentState);
}
