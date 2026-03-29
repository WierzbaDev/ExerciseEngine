package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentError;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentException;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.PaymentVerificationFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class VerifyPaymentTransactionUseCase {

    private final PaymentTransactionRepository repository;
    private final SubscriptionRepository subscriptionRepository;
    private final PaymentVerificationFactory factory;

    @Transactional
    public void execute(String keycloakId, PaymentVerificationCommand cmd) {

        String resolvedKeycloakId = resolveUserId(keycloakId, cmd.purchaseToken());

        if (resolvedKeycloakId == null) {
            log.warn("Purchase not found for purchase token {}", cmd.purchaseToken());
            return;
        }

        var provider = factory.getProvider(cmd.provider());
        var result = provider.verify(cmd.purchaseToken(), cmd.productId());

        log.info("[VERIFY] Google result: valid={} expiryMillis={} paymentState={}",
                result.valid(), result.expiryTimeMillis(), result.paymentState());

        if (!result.valid()) {
            throw new PaymentException(PaymentError.INVALID_PAYMENT);
        }

        var userId = new UserId(resolvedKeycloakId);

        PaymentTransaction tx = repository.findByProviderTransactionId(cmd.purchaseToken())
                .orElseGet(() -> PaymentTransaction.create(
                        userId,
                        cmd.provider(),
                        cmd.productId(),
                        cmd.purchaseToken()
                ));

        tx.updateFromVerification(
                result.expiryTimeMillis(),
                result.paymentState()
        );

        repository.save(tx);

        Subscription subscription = subscriptionRepository.findByUserId(userId)
                        .orElseGet(() -> Subscription.create(userId));

        subscription.updateFromPayment(
                tx.getExpiryTime(),
                tx.getPaymentState()
        );

        subscriptionRepository.save(subscription);

        log.info("Payment processed token={}", cmd.purchaseToken());
    }

    private String resolveUserId(String keycloakId, String purchaseToken) {
        if (keycloakId != null && !keycloakId.isEmpty()) {
            return keycloakId;
        }

        return repository.findByProviderTransactionId(purchaseToken)
                .map(tx -> tx.getUserId().keycloakId())
                .orElse(null);
    }
}
