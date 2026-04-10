package com.wierzbadev.exerciseengine.billing.domain.subscription;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Subscription {

    private UUID subscriptionId;

    private UserId userId;

    private PlanType planType;

    private SubscriptionStatus status;

    private Instant expiresAt;

    private int trialLimit;

    private int trialUsed;

    public static Subscription create(
            UserId userId
    ) {
        return new Subscription(
                null,
                userId,
                PlanType.TRIAL,
                SubscriptionStatus.ACTIVE,
                null,
                1, // LIMIT
                0
        );
    }

    public static Subscription restore(
            UUID id,
            UserId userId,
            PlanType planType,
            SubscriptionStatus status,
            Instant expiresAt,
            int trialLimit,
            int trialUsed
    ) {
        return new Subscription(
                id,
                userId,
                planType,
                status,
                expiresAt,
                trialLimit,
                trialUsed
        );
    }

    public boolean isPremiumActive() {
        return planType == PlanType.PREMIUM
                && status == SubscriptionStatus.ACTIVE
                && expiresAt != null
                && expiresAt.isAfter(Instant.now());
    }

    public boolean canWorkout() {

        if (isPremiumActive()) {
            return true;
        }

        return trialUsed < trialLimit;
    }

    public void consumeTrialWorkout() {
        if (planType != PlanType.TRIAL) {
            return;
        }

        trialUsed++;

        if (trialUsed >= trialLimit) {
            status = SubscriptionStatus.EXPIRED;
        }
    }

    @Deprecated
    public void activatePremiumForDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be greater than zero");
        }

        this.planType = PlanType.PREMIUM;
        this.status = SubscriptionStatus.ACTIVE;
        this.expiresAt = Instant.now().plus(days, ChronoUnit.DAYS);
    }

    @Deprecated
    public void extendPremiumForDays(int days) {
        Instant now = Instant.now();

        if (this.expiresAt != null && this.expiresAt.isAfter(now)) {
            this.expiresAt = this.expiresAt.plus(days, ChronoUnit.DAYS);
        } else {
            this.expiresAt = now.plus(days, ChronoUnit.DAYS);
        }

        this.planType = PlanType.PREMIUM;
        this.status = SubscriptionStatus.ACTIVE;
    }

    public int getTrialRemaining() {
        return trialLimit - trialUsed;
    }

    public void updateFromPayment(Instant expiryTime, Integer paymentState) {

        // if we got data -> update
        if (paymentState != null && paymentState == 1 && expiryTime != null) {
            this.planType = PlanType.PREMIUM;
            this.status = SubscriptionStatus.ACTIVE;
            this.expiresAt = expiryTime;
            return;
        }

        // if expiry is known and really is expired
        if (expiryTime != null && expiryTime.isBefore(Instant.now())) {
            this.status = SubscriptionStatus.EXPIRED;
            this.expiresAt = expiryTime;
        }
    }
}
