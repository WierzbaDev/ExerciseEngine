package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionEvent;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class HandleSubscriptionEventsUseCase {

    private final PaymentTransactionRepository paymentTransactionRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final VerifyPaymentTransactionUseCase verifyPaymentTransactionUseCase;

    @Transactional
    public void execute(SubscriptionEvent event) {
        log.info("[SUB] Handling event type={} token={}", event.type(), event.purchaseToken());

        switch (event.type()) {
            case PURCHASE -> handleActivation(event);
            case RENEWED ->  handleRenewed(event);
            case CANCELED, EXPIRED, REVOKED -> handleDeactivation(event);
            default -> log.warn("[SUB] Unhandled event type={}", event.type());
        }
    }

    private void handleActivation(SubscriptionEvent event) {
        var tx = paymentTransactionRepository
                .findByProviderTransactionId(event.purchaseToken())
                .orElse(null);

        if (tx == null) {
            log.warn("[SUB] Transaction not found for token={} — skipping activation", event.purchaseToken());
            return;
        }

        if (isStaleEvent(tx, event)) {
            log.warn("[SUB] Ignoring stale event token={}", event.purchaseToken());
            return;
        }

        tx.updateFromVerification(
                event.expiryAt() != null ? event.expiryAt().toEpochMilli() : null,
                event.paymentState()
        );
        paymentTransactionRepository.save(tx);

        Subscription sub = subscriptionRepository
                .findByUserId(tx.getUserId())
                .orElseGet(() -> Subscription.create(tx.getUserId()));

        sub.updateFromPayment(event.expiryAt(), event.paymentState());
        subscriptionRepository.save(sub);

        log.info("[SUB] Activated subscription user={}", tx.getUserId().keycloakId());
    }

    private void handleDeactivation(SubscriptionEvent event) {
        var tx = paymentTransactionRepository
                .findByProviderTransactionId(event.purchaseToken())
                .orElse(null);

        if (tx == null) {
            log.warn("[SUB] Transaction not found for token={} — skipping deactivation", event.purchaseToken());
            return;
        }

        Subscription sub = subscriptionRepository
                .findByUserId(tx.getUserId())
                .orElse(null);

        if (sub == null) {
            log.warn("[SUB] Subscription not found for user={}", tx.getUserId().keycloakId());
            return;
        }

        if (sub.getExpiresAt() != null
                && tx.getExpiryTime() != null
                && sub.getExpiresAt().isAfter(tx.getExpiryTime())) {
            log.info("[SUB] Skipping deactivation - newer subscription exists, user={} subExpiresAt={} txExpiryTime={}",
                    tx.getUserId().keycloakId(), sub.getExpiresAt(), tx.getExpiryTime());
            return;
        }

        sub.updateFromPayment(null, 0);
        subscriptionRepository.save(sub);

        log.info("[SUB] Deactivated subscription user={} reason={}", tx.getUserId().keycloakId(), event.type());
    }

    private void handleRenewed(SubscriptionEvent event) {
        if (event.productId() == null) {
            log.warn("[SUB] RENEWED event missing productId, token={}", event.purchaseToken());
            return;
        }

        log.info("[SUB] RENEWED — re-verifying via Google Play, token={}", event.purchaseToken());

        verifyPaymentTransactionUseCase.execute(
                null,
                new PaymentVerificationCommand(
                        Provider.GOOGLE,
                        event.productId(),
                        event.purchaseToken()
                )
        );
    }

    private boolean isStaleEvent(PaymentTransaction tx, SubscriptionEvent event) {
        return tx.getExpiryTime() != null
                && event.expiryAt() != null
                && event.expiryAt().isBefore(tx.getExpiryTime());
    }
}