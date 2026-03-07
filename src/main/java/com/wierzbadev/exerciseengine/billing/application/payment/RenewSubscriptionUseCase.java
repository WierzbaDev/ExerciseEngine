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
    public void execute(String keycloakId, String receipt) {

        var userId = new UserId(keycloakId);

        Subscription subscription = repository.findByUserId(userId)
                .orElseThrow();

        if (paymentRepository.existsByReceipt(receipt)) {
            log.warn("Duplicate renew receipt found for receipt: {}", receipt);
            return;
        }


        subscription.extendPremiumForDays(30);


        PaymentTransaction transaction = paymentRepository.findByUserId(userId)
                        .orElseThrow();

        transaction.updateReceipt(receipt);

        repository.save(subscription);
        paymentRepository.save(transaction);
    }
}
