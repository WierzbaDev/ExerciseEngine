package com.wierzbadev.exerciseengine.billing.domain.payment;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class PaymentTransaction {

    private String id;

    private UserId userId;

    private Provider provider;

    private String productId;

    private PaymentStatus status;

    private String recipe;

    private Instant createdAt;

    public static PaymentTransaction create(
            UserId id,
            Provider provider,
            String productId,
            String recipe
    ) {
        return new PaymentTransaction(
                null,
                id,
                provider,
                productId,
                PaymentStatus.SUCCESS,
                recipe,
                Instant.now()
        );
    }

    public static PaymentTransaction restore(
            String id,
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

    public void updateReceipt(String receipt) {
        this.recipe = receipt;
    }
}
