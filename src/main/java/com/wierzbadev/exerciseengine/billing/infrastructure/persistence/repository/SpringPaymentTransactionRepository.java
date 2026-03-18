package com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.billing.infrastructure.entity.PaymentTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringPaymentTransactionRepository extends JpaRepository<PaymentTransactionEntity, String> {
    Optional<PaymentTransactionEntity> findByKeycloakId(String keycloakId);

    boolean existsByProviderTransactionId(String providerTransactionId);

    void deleteByKeycloakId(String keycloakId);
}
