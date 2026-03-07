package com.wierzbadev.exerciseengine.billing.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.infrastructure.persistence.repository.SpringSubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaSubscriptionRepository implements SubscriptionRepository {

    private final SpringSubscriptionRepository repository;

    @Override
    public Optional<Subscription> findByUserId(UserId userId) {
        return Optional.empty();
    }

    @Override
    public boolean existsByUserId(UserId userId) {
        return repository.existsByKeycloakId(userId.keycloakId());
    }

    @Override
    public void save(Subscription subscription) {

    }
}
