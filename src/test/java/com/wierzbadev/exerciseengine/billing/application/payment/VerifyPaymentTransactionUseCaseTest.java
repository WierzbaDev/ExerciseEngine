package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.VerificationProvider;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentException;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.PlanType;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionStatus;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.PaymentVerificationFactory;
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
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VerifyPaymentTransactionUseCaseTest {

    @Mock
    private PaymentTransactionRepository transactionRepository;

    @Mock
    private SubscriptionRepository subscriptionRepository;

    @Mock
    private PaymentVerificationFactory factory;

    @Mock
    private VerificationProvider verificationProvider;

    @InjectMocks
    private VerifyPaymentTransactionUseCase useCase;

    @Test
    void shouldVerifyGooglePaymentAndActivatePremiumSubscription() {
        String keycloakId = "google-user";
        String productId = "premium_monthly";
        String transactionId = "google-tx";
        Instant expiry = Instant.now().plusSeconds(3600).truncatedTo(ChronoUnit.MILLIS);
        UserId userId = new UserId(keycloakId);

        when(factory.getProvider(Provider.GOOGLE)).thenReturn(verificationProvider);
        when(verificationProvider.verify(any())).thenReturn(
                new VerificationResult(true, expiry.toEpochMilli(), 1, transactionId)
        );
        when(transactionRepository.findByProviderTransactionId(transactionId)).thenReturn(Optional.of(
                PaymentTransaction.restore(
                        UUID.randomUUID(),
                        userId,
                        Provider.GOOGLE,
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

        useCase.execute(keycloakId, new PaymentVerificationCommand(Provider.GOOGLE, productId, "purchase-token"));

        verify(transactionRepository).upsert(
                keycloakId,
                "GOOGLE",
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
    void shouldVerifyApplePaymentAndActivatePremiumSubscription() {
        String keycloakId = "apple-user";
        String productId = "premium_yearly";
        String transactionId = "apple-original-tx";
        Instant expiry = Instant.now().plusSeconds(7200).truncatedTo(ChronoUnit.MILLIS);
        UserId userId = new UserId(keycloakId);
        Subscription existingSubscription = Subscription.create(userId);

        when(factory.getProvider(Provider.APPLE)).thenReturn(verificationProvider);
        when(verificationProvider.verify(any())).thenReturn(
                new VerificationResult(true, expiry.toEpochMilli(), 1, transactionId)
        );
        when(transactionRepository.findByProviderTransactionId(transactionId)).thenReturn(Optional.of(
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
        when(subscriptionRepository.findByUserId(userId)).thenReturn(Optional.of(existingSubscription));

        useCase.execute(keycloakId, new PaymentVerificationCommand(Provider.APPLE, productId, "signed-transaction"));

        verify(transactionRepository).upsert(
                keycloakId,
                "APPLE",
                productId,
                "SUCCESS",
                transactionId,
                expiry,
                1
        );
        verify(subscriptionRepository).save(existingSubscription);
        assertTrue(existingSubscription.isPremiumActive());
    }

    @Test
    void shouldThrowWhenPaymentVerificationFails() {
        when(factory.getProvider(Provider.GOOGLE)).thenReturn(verificationProvider);
        when(verificationProvider.verify(any())).thenReturn(
                new VerificationResult(false, null, null, null)
        );

        assertThrows(PaymentException.class, () ->
                useCase.execute("user", new PaymentVerificationCommand(Provider.GOOGLE, "premium", "token"))
        );
    }

    @Test
    void shouldResolveUserFromExistingTransactionWhenKeycloakIdIsMissing() {
        String productId = "premium_monthly";
        String transactionId = "renew-tx";
        Instant expiry = Instant.now().plusSeconds(3600).truncatedTo(ChronoUnit.MILLIS);
        UserId userId = new UserId("resolved-user");
        Subscription existingSubscription = Subscription.create(userId);

        when(factory.getProvider(Provider.GOOGLE)).thenReturn(verificationProvider);
        when(verificationProvider.verify(any())).thenReturn(
                new VerificationResult(true, expiry.toEpochMilli(), 1, transactionId)
        );
        when(transactionRepository.findByProviderTransactionId(transactionId)).thenReturn(Optional.of(
                PaymentTransaction.restore(
                        UUID.randomUUID(),
                        userId,
                        Provider.GOOGLE,
                        productId,
                        PaymentStatus.SUCCESS,
                        transactionId,
                        expiry,
                        1,
                        Instant.now(),
                        Instant.now()
                )
        ));
        when(subscriptionRepository.findByUserId(userId)).thenReturn(Optional.of(existingSubscription));

        useCase.execute(null, new PaymentVerificationCommand(Provider.GOOGLE, productId, "purchase-token"));

        verify(transactionRepository).upsert(
                "resolved-user",
                "GOOGLE",
                productId,
                "SUCCESS",
                transactionId,
                expiry,
                1
        );
        verify(subscriptionRepository).save(existingSubscription);
    }
}
