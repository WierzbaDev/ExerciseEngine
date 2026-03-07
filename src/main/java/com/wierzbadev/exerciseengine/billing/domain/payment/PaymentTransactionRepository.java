package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;

import java.util.Optional;

public interface PaymentTransactionRepository {
    void save(PaymentTransaction transaction);
    boolean existsByReceipt(String receipt);
    Optional<PaymentTransaction> findByUserId(UserId userId);
}
