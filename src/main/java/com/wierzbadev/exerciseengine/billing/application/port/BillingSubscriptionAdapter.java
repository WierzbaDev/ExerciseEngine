package com.wierzbadev.exerciseengine.billing.application.port;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionStatus;
import com.wierzbadev.exerciseengine.identity.application.port.UserSubscriptionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class BillingSubscriptionAdapter implements UserSubscriptionPort {

    private final PaymentTransactionRepository paymentTransactionRepository;
    private final SubscriptionRepository repository;

    @Override
    @Transactional
    public SubscriptionDto getSubscription(String keycloakId) {

        var now = Instant.now();

        var tx = paymentTransactionRepository
                .findTopByKeycloakIdAndStatusAndExpiryAtAfterOrderByExpiryAtDesc(
                        keycloakId,
                        PaymentStatus.SUCCESS,
                        now
                )
                .orElse(null);

        return repository.findByUserId(new UserId(keycloakId))
                .map(s -> {
                    refreshSubscriptionStatus(s, now);
                    return toDto(s, tx);
                })
                .orElseGet(() -> {

                    Subscription sub = Subscription.create(new UserId(keycloakId));

                    repository.save(sub);

                    return toDto(sub, tx);
                });
    }

    private void refreshSubscriptionStatus(Subscription subscription, Instant now) {
        if (subscription.getStatus() == SubscriptionStatus.ACTIVE
                && subscription.getExpiresAt() != null
                && subscription.getExpiresAt().isBefore(now)) {
            subscription.updateFromPayment(subscription.getExpiresAt(), 0);
            repository.save(subscription);
        }
    }

    private SubscriptionDto toDto(Subscription subscription, PaymentTransaction tx) {
        return new SubscriptionDto(
                subscription.getStatus(),
                tx == null ? null : tx.getProductId(),
                subscription.getExpiresAt(),
                subscription.getTrialLimit(),
                subscription.getTrialUsed(),
                subscription.getExpiresAt()
        );
    }
}
