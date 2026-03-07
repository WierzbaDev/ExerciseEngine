package com.wierzbadev.exerciseengine.billing.domain.subscription;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;

import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findByUserId(UserId userId);

    boolean existsByUserId(UserId userId);

    void save(Subscription subscription);
}
