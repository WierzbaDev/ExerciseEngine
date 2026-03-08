package com.wierzbadev.exerciseengine.billing.application.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransaction;
import com.wierzbadev.exerciseengine.billing.domain.payment.PaymentTransactionRepository;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RenewSubscriptionUseCaseTest {

    @Mock
    SubscriptionRepository repository;

    @Mock
    PaymentTransactionRepository paymentRepository;

    @Mock
    Subscription subscription;

    @Test
    void should_renew_subscription() {

        String userIdRaw = "abc";

        RenewSubscribeCommand cmd = new RenewSubscribeCommand(
                Provider.GOOGLE,
                "product1",
                "tx123"
        );

        UserId userId = new UserId(userIdRaw);

        when(paymentRepository.existsByProviderTransactionId(cmd.providerTransactionId()))
                .thenReturn(false);

        when(repository.findByUserId(userId))
                .thenReturn(Optional.of(subscription));

        RenewSubscriptionUseCase useCase =
                new RenewSubscriptionUseCase(repository, paymentRepository);

        useCase.execute(userIdRaw, cmd);

        verify(subscription).extendPremiumForDays(30);

        verify(repository).save(subscription);

        ArgumentCaptor<PaymentTransaction> captor =
                ArgumentCaptor.forClass(PaymentTransaction.class);

        verify(paymentRepository).save(captor.capture());

        PaymentTransaction savedTransaction = captor.getValue();

        assertNotNull(savedTransaction);
    }

    @Test
    void should_not_renew_when_duplicate_transaction() {

        String userIdRaw = "abc";

        RenewSubscribeCommand cmd = new RenewSubscribeCommand(
                Provider.GOOGLE,
                "product1",
                "tx123"
        );

        when(paymentRepository.existsByProviderTransactionId(cmd.providerTransactionId()))
                .thenReturn(true);

        RenewSubscriptionUseCase useCase =
                new RenewSubscriptionUseCase(repository, paymentRepository);

        useCase.execute(userIdRaw, cmd);

        verify(repository, never()).findByUserId(any());
        verify(repository, never()).save(any());
        verify(paymentRepository, never()).save(any());
    }

    @Test
    void should_throw_when_subscription_not_found() {

        String userIdRaw = "abc";

        RenewSubscribeCommand cmd = new RenewSubscribeCommand(
                Provider.GOOGLE,
                "product1",
                "tx123"
        );

        UserId userId = new UserId(userIdRaw);

        when(paymentRepository.existsByProviderTransactionId(cmd.providerTransactionId()))
                .thenReturn(false);

        when(repository.findByUserId(userId))
                .thenReturn(Optional.empty());

        RenewSubscriptionUseCase useCase =
                new RenewSubscriptionUseCase(repository, paymentRepository);

        assertThrows(RuntimeException.class,
                () -> useCase.execute(userIdRaw, cmd));
    }
}