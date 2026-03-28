package com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.infrastructure.entity.PaymentTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface SpringPaymentTransactionRepository extends JpaRepository<PaymentTransactionEntity, UUID> {
    Optional<PaymentTransactionEntity> findByKeycloakId(String keycloakId);

    boolean existsByProviderTransactionId(String providerTransactionId);

    void deleteByKeycloakId(String keycloakId);

    Optional<PaymentTransactionEntity> findByProviderTransactionId(String providerTransactionId);

    Optional<PaymentTransactionEntity> findTopByKeycloakIdAndStatusAndExpiryAtAfterOrderByExpiryAtDesc(String keycloakId, PaymentStatus status, Instant expiryAtAfter);
}
