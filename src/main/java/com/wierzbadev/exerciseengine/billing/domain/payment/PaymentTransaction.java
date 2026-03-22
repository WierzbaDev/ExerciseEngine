package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PaymentTransaction {

    private UUID id;

    private UserId userId;

    private Provider provider;

    private String productId;

    private PaymentStatus status;

    private String providerTransactionId;

    private Instant createdAt;

    public static PaymentTransaction create(
            UserId userId,
            Provider provider,
            String productId,
            String recipe
    ) {
        return new PaymentTransaction(
                null,
                userId,
                provider,
                productId,
                PaymentStatus.SUCCESS,
                recipe,
                Instant.now()
        );
    }

    public static PaymentTransaction restore(
            UUID id,
            UserId userId,
            Provider provider,
            String productId,
            PaymentStatus status,
            String recipe,
            Instant creationTime
    ) {
        return new PaymentTransaction(
                id,
                userId,
                provider,
                productId,
                status,
                recipe,
                creationTime
        );
    }
}
