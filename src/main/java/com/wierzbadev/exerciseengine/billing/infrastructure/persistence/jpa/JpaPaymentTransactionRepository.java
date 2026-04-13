package com.wierzbadev.exerciseengine.billing.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.infrastructure.mapper.PaymentTransactionMapper;
import com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository.SpringPaymentTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaPaymentTransactionRepository implements PaymentTransactionRepository {

    private final SpringPaymentTransactionRepository repository;
    private final PaymentTransactionMapper mapper;

    @Override
    public void save(PaymentTransaction transaction) {
        repository.save(mapper.toEntity(transaction));
    }

    @Override
    public boolean existsByProviderTransactionId(String providerTransactionId) {
        return repository.existsByProviderTransactionId(providerTransactionId);
    }

    @Override
    public Optional<PaymentTransaction> findByUserId(UserId userId) {
        return repository.findByKeycloakId(userId.keycloakId())
                .map(mapper::toDomain);
    }

    @Override
    public Optional<PaymentTransaction> findByProviderTransactionId(String providerTransactionId) {
        return repository.findByProviderTransactionId(providerTransactionId)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<PaymentTransaction> findTopByKeycloakIdAndStatusAndExpiryAtAfterOrderByExpiryAtDesc(String keycloakId, PaymentStatus status, Instant now) {
        return repository.findTopByKeycloakIdAndStatusAndExpiryAtAfterOrderByExpiryAtDesc(keycloakId, status, now)
                .map(mapper::toDomain);
    }

    @Override
    public void upsert(String keycloakId, String provider, String productId, String status, String providerTransactionId, Instant expiryAt, Integer paymentState) {
        repository.upsert(keycloakId, provider, productId, status, providerTransactionId, expiryAt, paymentState);
    }
}
