package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentException;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.AppleStoreVerifier;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.GooglePlayVerifier;
import com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider.PaymentVerificationFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VerifyPaymentTransactionUseCaseTest {

    @Mock
    PaymentTransactionRepository transactionRepository;

    @Mock
    SubscriptionRepository subscriptionRepository;

    @Mock
    PaymentVerificationFactory factory;

    @Mock
    Subscription subscription;

    @Mock
    GooglePlayVerifier googlePlayVerifier;

    @InjectMocks
    VerifyPaymentTransactionUseCase useCase;

    @Test
    void shouldVerifyPaymentAndActivatePremium() {

        var receipt = "abcd";

        when(factory.getProvider(Provider.GOOGLE)).thenReturn(googlePlayVerifier);
        when(googlePlayVerifier.verify(any())).thenReturn(true);

        when(transactionRepository.existsByProviderTransactionId(any())).thenReturn(false);
        when(subscriptionRepository.findByUserId(any())).thenReturn(Optional.of(subscription));

        useCase.execute("abcd", new PaymentVerificationCommand(
                Provider.GOOGLE,
                "abcd",
                receipt
        ));

        verify(transactionRepository).save(any());
        verify(subscription).activatePremiumForDays(30);
        verify(subscriptionRepository).save(any());
    }

    @Test
    void shouldThrowInvalidPaymentTransactionException() {
        when(factory.getProvider(Provider.GOOGLE)).thenReturn(googlePlayVerifier);

        when(googlePlayVerifier.verify(any())).thenReturn(false);

        assertThrows(PaymentException.class, () -> useCase.execute("abcd", new PaymentVerificationCommand(
            Provider.GOOGLE,
            "",
            ""
        )));
    }

    @Test
    void shouldCreateNewSubscriptionWhenNotFound() {

        try (MockedStatic<Subscription> mocked = mockStatic(Subscription.class)) {

            mocked.when(() -> Subscription.create(any()))
                    .thenReturn(subscription);

            when(factory.getProvider(Provider.GOOGLE)).thenReturn(googlePlayVerifier);
            when(googlePlayVerifier.verify(any())).thenReturn(true);
            when(transactionRepository.existsByProviderTransactionId(any())).thenReturn(false);
            when(subscriptionRepository.findByUserId(any())).thenReturn(Optional.empty());

            useCase.execute("user", new PaymentVerificationCommand(
                    Provider.GOOGLE,
                    "abcd",
                    "receipt"
            ));

            verify(subscription).activatePremiumForDays(30);
            verify(subscriptionRepository).save(subscription);
            verify(transactionRepository).save(any());
        }
    }

    @Test
    void shouldIgnoreWhenTransactionAlreadyProcessed() {
        when(factory.getProvider(Provider.GOOGLE)).thenReturn(googlePlayVerifier);
        when(googlePlayVerifier.verify(any())).thenReturn(true);

        when(transactionRepository.existsByProviderTransactionId(any())).thenReturn(true);

        verify(subscriptionRepository, never()).save(any());

        useCase.execute("user", new PaymentVerificationCommand(
                Provider.GOOGLE,
                "abcd",
                "receipt"
        ));
    }
}