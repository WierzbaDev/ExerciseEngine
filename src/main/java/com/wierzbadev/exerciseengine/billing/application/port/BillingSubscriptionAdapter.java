package com.wierzbadev.exerciseengine.billing.application.port;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.identity.application.port.UserSubscriptionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class BillingSubscriptionAdapter implements UserSubscriptionPort {

    private final SubscriptionRepository repository;

    @Override
    @Transactional
    public SubscriptionDto getSubscription(String keycloakId) {

        return repository.findByUserId(new UserId(keycloakId))
                .map(this::toDto)
                .orElseGet(() -> {

                    Subscription sub = Subscription.create(new UserId(keycloakId));

                    repository.save(sub);

                    return toDto(sub);
                });
    }

    private SubscriptionDto toDto(Subscription subscription) {
        return new SubscriptionDto(
                subscription.getStatus(),
                subscription.getTrialLimit(),
                subscription.getTrialUsed(),
                subscription.getExpiresAt()
        );
    }
}
