package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;

import java.util.Optional;

public interface PaymentTransactionRepository {
    void save(PaymentTransaction transaction);
    boolean existsByProviderTransactionId(String providerTransactionId);
    Optional<PaymentTransaction> findByUserId(UserId userId);
    Optional<PaymentTransaction> findByProviderTransactionId(String providerTransactionId);
}
