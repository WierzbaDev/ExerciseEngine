package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.application.payment.events.AppleNotificationEvent;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class HandleAppleNotificationUseCase {

    private final PaymentTransactionRepository transactionRepository;
    private final SubscriptionRepository subscriptionRepository;

    @Transactional
    public void handle(AppleNotificationEvent event) {

        switch (event.type()) {
            case SUBSCRIBED -> handleSubscribed(event);
            case REFUNDED -> handleRefunded(event);
            case RENEWED -> handleRenewed(event);
            case CANCELLED -> handleCancelled(event);
            case EXPIRED -> handleExpired(event);
        }
    }

    private void handleSubscribed(AppleNotificationEvent event) {
        updateSubscription(
                event.originalTransactionId(),
                event.expiresAt(),
                1
        );
    }

    private void handleRenewed(AppleNotificationEvent event) {
        updateSubscription(
                event.originalTransactionId(),
                event.expiresAt(),
                1
        );
    }

    private void handleCancelled(AppleNotificationEvent event) {
        updateSubscription(
                event.originalTransactionId(),
                event.expiresAt(),
                1
        );
    }

    private void handleExpired(AppleNotificationEvent event) {
        updateSubscription(
                event.originalTransactionId(),
                event.expiresAt(),
                0
        );
    }

    private void handleRefunded(AppleNotificationEvent event) {
        updateSubscription(
                event.originalTransactionId(),
                Instant.now(),
                0
        );
    }

    private void handleGracePeriodExpired(AppleNotificationEvent event) {
        updateSubscription(
                event.originalTransactionId(),
                event.expiresAt(),
                0
        );
    }

    private void updateSubscription(String originalTransactionId,
                                    Instant expiry,
                                    Integer paymentState) {

        var txOpt = transactionRepository
                .findByProviderTransactionId(originalTransactionId);

        if (txOpt.isEmpty()) {
            log.warn("Transaction not found: {}", originalTransactionId);
            return;
        }

        var tx = txOpt.get();
        var userId = tx.getUserId();

        // update transaction
        transactionRepository.upsert(
                userId.keycloakId(),
                "APPLE",
                tx.getProductId(),
                "SUCCESS",
                originalTransactionId,
                expiry,
                paymentState
        );

        var updatedTx = transactionRepository
                .findByProviderTransactionId(originalTransactionId)
                .orElseThrow();

        var subscription = subscriptionRepository
                .findByUserId(userId)
                .orElseGet(() -> Subscription.create(userId));

        subscription.updateFromPayment(
                updatedTx.getExpiryTime(),
                updatedTx.getPaymentState()
        );

        subscriptionRepository.save(subscription);
    }
}
