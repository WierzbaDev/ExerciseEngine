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
import org.springframework.dao.DataIntegrityViolationException;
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

        var provider = factory.getProvider(cmd.provider());
        var result = provider.verify(cmd.purchaseToken(), cmd.productId());

        log.info("[VERIFY] {} result: valid={} expiryMillis={} paymentState={}",
                cmd.provider(),
                result.valid(),
                result.expiryTimeMillis(),
                result.paymentState());

        if (!result.valid()) {
            throw new PaymentException(PaymentError.INVALID_PAYMENT);
        }

        String resolvedKeycloakId = resolveUserId(keycloakId, result.transactionId());

        if (resolvedKeycloakId == null) {
            log.warn("Purchase not found for transactionId {}", result.transactionId());
            return;
        }

        var userId = new UserId(resolvedKeycloakId);

        PaymentTransaction tx;

        try {
            tx = PaymentTransaction.create(
                    userId,
                    cmd.provider(),
                    cmd.productId(),
                    result.transactionId()
            );

            tx.updateFromVerification(
                    result.expiryTimeMillis(),
                    result.paymentState()
            );

            repository.save(tx);

        } catch (DataIntegrityViolationException e) {

            log.info("Duplicate transaction detected (race): {}", result.transactionId());

            tx = repository.findByProviderTransactionId(result.transactionId())
                    .orElseThrow(() -> new RuntimeException("PaymentTransaction not found"));

            tx.updateFromVerification(
                    result.expiryTimeMillis(),
                    result.paymentState()
            );
        }

        Subscription subscription = subscriptionRepository.findByUserId(userId)
                .orElseGet(() -> Subscription.create(userId));

        subscription.updateFromPayment(
                tx.getExpiryTime(),
                tx.getPaymentState()
        );

        subscriptionRepository.save(subscription);

        log.info("Payment processed transactionId={}", result.transactionId());
    }

    private String resolveUserId(String keycloakId, String transactionId) {
        if (keycloakId != null && !keycloakId.isEmpty()) {
            return keycloakId;
        }

        return repository.findByProviderTransactionId(transactionId)
                .map(tx -> tx.getUserId().keycloakId())
                .orElse(null);
    }
}
