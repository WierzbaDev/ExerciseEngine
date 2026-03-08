package com.wierzbadev.exerciseengine.billing.application.entitlement;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.domain.subscription.exception.SubscriptionError;
import com.wierzbadev.exerciseengine.billing.domain.subscription.exception.SubscriptionException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EntitlementService {

    private final SubscriptionRepository repository;

    public boolean canWorkout(String userId) {
        Subscription subscription = repository.findByUserId(new UserId(userId))
                .orElseThrow(() -> new SubscriptionException(SubscriptionError.NOT_FOUND));

        return subscription.canWorkout();
    }

    public boolean isPremium(String userId) {
        Subscription subscription = repository.findByUserId(new UserId(userId))
                .orElseThrow(() -> new SubscriptionException(SubscriptionError.NOT_FOUND));

        return subscription.isPremiumActive();
    }
}
