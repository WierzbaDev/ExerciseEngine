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

    private Instant expiryTime;
    private Integer paymentState;

    private Instant createdAt;
    private Instant updatedAt;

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
                null,
                null,
                Instant.now(),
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
            Instant expiryTime,
            Integer paymentState,
            Instant creationTime,
            Instant updatedTime

    ) {
        return new PaymentTransaction(
                id,
                userId,
                provider,
                productId,
                status,
                recipe,
                expiryTime,
                paymentState,
                creationTime,
                updatedTime
        );
    }

    public void updateFromVerification(Long expiryMillis, Integer paymentState) {
        this.paymentState = paymentState;
        this.expiryTime = expiryMillis != null
                ? Instant.ofEpochMilli(expiryMillis)
                : null;

        this.status = (paymentState != null && paymentState == 1)
                ? PaymentStatus.SUCCESS
                : PaymentStatus.FAILED;

        this.updatedAt = Instant.now();
    }
}
