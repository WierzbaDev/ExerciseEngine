package com.wierzbadev.exerciseengine.billing.application.subscription;

import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentError;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentException;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.common.shared.events.UserCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CreateSubscriptionUseCase {

    private final SubscriptionRepository repository;

    @EventListener
    public void execute(UserCreatedEvent event) {

        if (repository.existsByUserId(new UserId(event.keycloakId()))) {
            log.warn("Duplicate event: create subscription for user: {}", event.keycloakId());
            return;
        }

        Subscription subscription = Subscription.create(new UserId(event.keycloakId()));

        repository.save(subscription);
        log.info("Created subscription: {} for user: {}", subscription.getSubscriptionId(), event.keycloakId());
    }
}
