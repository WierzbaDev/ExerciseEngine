package com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.infrastructure.entity.PaymentTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface SpringPaymentTransactionRepository extends JpaRepository<PaymentTransactionEntity, UUID> {
    Optional<PaymentTransactionEntity> findByKeycloakId(String keycloakId);

    boolean existsByProviderTransactionId(String providerTransactionId);

    void deleteByKeycloakId(String keycloakId);

    Optional<PaymentTransactionEntity> findByProviderTransactionId(String providerTransactionId);

    Optional<PaymentTransactionEntity> findTopByKeycloakIdAndStatusAndExpiryAtAfterOrderByExpiryAtDesc(String keycloakId, PaymentStatus status, Instant expiryAtAfter);

    @Modifying(clearAutomatically = true,  flushAutomatically = true)
    @Query(value = """
    INSERT INTO payment_transactions (
        id,
        keycloak_id,
        provider,
        product_id,
        status,
        provider_transaction_id,
        expiry_at,
        payment_state,
        created_at,
        updated_at
    )
    VALUES (
        gen_random_uuid(),
        :keycloakId,
        :provider,
        :productId,
        :status,
        :providerTransactionId,
        :expiryAt,
        :paymentState,
        now(),
        now()
    )
    ON CONFLICT (provider_transaction_id)
    DO UPDATE SET
        status = EXCLUDED.status,
        keycloak_id = EXCLUDED.keycloak_id,
        product_id = EXCLUDED.product_id,
        expiry_at = EXCLUDED.expiry_at,
        payment_state = EXCLUDED.payment_state,
        updated_at = now()
""", nativeQuery = true)
    void upsert(
            String keycloakId,
            String provider,
            String productId,
            String status,
            String providerTransactionId,
            Instant expiryAt,
            Integer paymentState
    );
}
