package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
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

        VerificationProvider provider = factory.getProvider(cmd.provider());
        boolean valid = provider.verify(cmd.providerTransactionId());

        var userId = new UserId(keycloakId);

        if (!valid) {
            throw new PaymentException(PaymentError.INVALID_PAYMENT);
        }

        if (repository.existsByProviderTransactionId(cmd.providerTransactionId())) {
            log.warn("Payment transaction already exists for providerTransactionId {}", cmd.providerTransactionId());
            return;
        }

        PaymentTransaction paymentTransaction = PaymentTransaction.create(
                userId,
                cmd.provider(),
                cmd.productId(),
                cmd.providerTransactionId()
        );

        repository.save(paymentTransaction);

        Subscription subscription = subscriptionRepository.findByUserId(userId)
                        .orElseGet(() -> Subscription.create(userId));

        subscription.activatePremiumForDays(30);
        log.info("Payment transaction activated for providerTransactionId {}", cmd.providerTransactionId());

        subscriptionRepository.save(subscription);
    }
}
