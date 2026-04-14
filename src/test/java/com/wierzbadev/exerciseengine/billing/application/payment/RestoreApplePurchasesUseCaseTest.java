package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.UnitTestConfig;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentException;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.PlanType;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionStatus;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.AppleReceiptVerifier;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.AppleRestoredPurchase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RestoreApplePurchasesUseCaseTest extends UnitTestConfig {

    @Mock
    private AppleReceiptVerifier appleReceiptVerifier;

    @Mock
    private PaymentTransactionRepository paymentTransactionRepository;

    @Mock
    private SubscriptionRepository subscriptionRepository;

    @InjectMocks
    private RestoreApplePurchasesUseCase useCase;

    @Test
    void shouldRestoreApplePurchaseAndActivateSubscription() {
        String keycloakId = "apple-user";
        String productId = "premium_yearly";
        String transactionId = "original-apple-tx";
        Instant expiry = Instant.now().plusSeconds(7200).truncatedTo(ChronoUnit.MILLIS);
        UserId userId = new UserId(keycloakId);

        when(appleReceiptVerifier.verifyReceipt("receipt-data")).thenReturn(
                new AppleRestoredPurchase(true, productId, transactionId, expiry.toEpochMilli(), 1)
        );
        when(paymentTransactionRepository.findByProviderTransactionId(transactionId)).thenReturn(Optional.of(
                PaymentTransaction.restore(
                        UUID.randomUUID(),
                        userId,
                        Provider.APPLE,
                        productId,
                        PaymentStatus.SUCCESS,
                        transactionId,
                        expiry,
                        1,
                        Instant.now(),
                        Instant.now()
                )
        ));
        when(subscriptionRepository.findByUserId(userId)).thenReturn(Optional.empty());

        useCase.execute(keycloakId, "receipt-data");

        verify(paymentTransactionRepository).upsert(
                keycloakId,
                "APPLE",
                productId,
                "SUCCESS",
                transactionId,
                expiry,
                1
        );

        ArgumentCaptor<Subscription> subscriptionCaptor = ArgumentCaptor.forClass(Subscription.class);
        verify(subscriptionRepository).save(subscriptionCaptor.capture());

        Subscription savedSubscription = subscriptionCaptor.getValue();
        assertEquals(PlanType.PREMIUM, savedSubscription.getPlanType());
        assertEquals(SubscriptionStatus.ACTIVE, savedSubscription.getStatus());
        assertEquals(expiry, savedSubscription.getExpiresAt());
    }

    @Test
    void shouldThrowWhenReceiptIsInvalid() {
        when(appleReceiptVerifier.verifyReceipt("bad-receipt")).thenReturn(AppleRestoredPurchase.invalid());

        assertThrows(PaymentException.class, () -> useCase.execute("apple-user", "bad-receipt"));
    }
}
