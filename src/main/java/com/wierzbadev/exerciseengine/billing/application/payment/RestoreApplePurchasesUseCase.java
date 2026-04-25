package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentError;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentException;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.AppleReceiptVerifier;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class RestoreApplePurchasesUseCase {

    private final AppleReceiptVerifier appleReceiptVerifier;
    private final PaymentTransactionRepository paymentTransactionRepository;
    private final SubscriptionRepository subscriptionRepository;

    @Transactional
    public void execute(String keycloakId, String receipt) {
        if (keycloakId == null || keycloakId.isBlank() || receipt == null || receipt.isBlank()) {
            throw new PaymentException(PaymentError.INVALID_PAYMENT);
        }

        var restoredPurchase = appleReceiptVerifier.verifyReceipt(receipt);
        if (!restoredPurchase.valid()) {
            log.warn("[Restore Purchases Apple] purchase not valid: {}", receipt);
            throw new PaymentException(PaymentError.INVALID_PAYMENT);
        }

        paymentTransactionRepository.upsert(
                keycloakId,
                "APPLE",
                restoredPurchase.productId(),
                "SUCCESS",
                restoredPurchase.originalTransactionId(),
                Instant.ofEpochMilli(restoredPurchase.expiryTimeMillis()),
                restoredPurchase.paymentState()
        );

        var userId = new UserId(keycloakId);
        PaymentTransaction tx = paymentTransactionRepository
                .findByProviderTransactionId(restoredPurchase.originalTransactionId())
                .orElseThrow(() -> new RuntimeException("PaymentTransaction not found after restore"));

        Subscription subscription = subscriptionRepository.findByUserId(userId)
                .orElseGet(() -> Subscription.create(userId));

        subscription.updateFromPayment(
                tx.getExpiryTime(),
                tx.getPaymentState()
        );

        subscriptionRepository.save(subscription);

        log.info("Apple restore processed transactionId={} productId={} user={}",
                restoredPurchase.originalTransactionId(),
                restoredPurchase.productId(),
                keycloakId);
    }
}
