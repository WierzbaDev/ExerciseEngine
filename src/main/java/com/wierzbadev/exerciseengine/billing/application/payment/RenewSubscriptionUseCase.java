package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class RenewSubscriptionUseCase {

    private final SubscriptionRepository repository;
    private final PaymentTransactionRepository paymentRepository;

    @Transactional
    public void execute(String keycloakId, RenewSubscribeCommand cmd) {

        var userId = new UserId(keycloakId);

        if (paymentRepository.existsByProviderTransactionId(cmd.providerTransactionId())) {
            log.warn("Duplicate renew providerTransactionId found for providerTransactionId: {}", cmd.providerTransactionId());
            return;
        }

        Subscription subscription = repository.findByUserId(userId)
                .orElseThrow();

        subscription.extendPremiumForDays(30);
        log.info("Renew subscription for providerTransactionId: {}", cmd.providerTransactionId());


        PaymentTransaction transaction = PaymentTransaction.create(
                userId,
                cmd.provider(),
                cmd.productId(),
                cmd.providerTransactionId()
        );

        repository.save(subscription);
        paymentRepository.save(transaction);
    }
}
