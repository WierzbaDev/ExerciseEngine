package com.wierzbadev.exerciseengine.billing.application.entitlement;

import com.wierzbadev.exerciseengine.billing.application.entitlement.port.EntitlementQuery;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.domain.subscription.exception.SubscriptionError;
import com.wierzbadev.exerciseengine.billing.domain.subscription.exception.SubscriptionException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EntitlementService implements EntitlementQuery {

    private final SubscriptionRepository repository;

    @Override
    public boolean canWorkout(String userId) {
        return getSubscription(userId).canWorkout();
    }

    @Override
    public boolean isPremium(String userId) {
        return getSubscription(userId).isPremiumActive();
    }

    private Subscription getSubscription(String userId) {
        return repository.findByUserId(new UserId(userId))
                .orElseThrow(() -> new SubscriptionException(SubscriptionError.NOT_FOUND));
    }
}
