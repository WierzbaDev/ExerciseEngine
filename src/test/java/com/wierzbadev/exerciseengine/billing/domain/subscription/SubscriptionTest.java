package com.wierzbadev.exerciseengine.billing.domain.subscription;

import com.wierzbadev.exerciseengine.UnitTestConfig;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SubscriptionTest extends UnitTestConfig {


    @Test
    void should_create_new() {
        var id = new UserId("abc");
        Subscription subscription = Subscription.create(id);

        assertNull(subscription.getSubscriptionId());
        assertNotNull(subscription.getUserId());
        assertEquals(PlanType.TRIAL, subscription.getPlanType());
        assertEquals(SubscriptionStatus.ACTIVE, subscription.getStatus());
        assertNull(subscription.getExpiresAt());
        assertEquals(1, subscription.getTrialLimit());
        assertEquals(0, subscription.getTrialUsed());
    }

    @Test
    void should_not_override_active_subscription_with_expired_data() {
        Subscription sub = Subscription.create(new UserId("abcd"));

        Instant validFuture = Instant.now().plusSeconds(600);
        Instant past = Instant.now().minusSeconds(10);

        sub.updateFromPayment(validFuture, 1);

        assertEquals(SubscriptionStatus.ACTIVE, sub.getStatus());

        sub.updateFromPayment(past, 1);

        assertEquals(SubscriptionStatus.ACTIVE, sub.getStatus());
    }

    @Test
    void should_restore_from_entity() {
        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var plan = PlanType.PREMIUM;
        var status = SubscriptionStatus.ACTIVE;
        var expiresAt = Instant.now().plus(5, ChronoUnit.DAYS);
        var trialLimit = 4;
        var used = 2;

        Subscription subscription = Subscription.restore(
                id,
                userId,
                plan,
                status,
                expiresAt,
                trialLimit,
                used
        );

        assertEquals(id, subscription.getSubscriptionId());
        assertEquals(userId, subscription.getUserId());
        assertEquals(plan, subscription.getPlanType());
        assertEquals(SubscriptionStatus.ACTIVE, subscription.getStatus());
        assertEquals(expiresAt, subscription.getExpiresAt());
        assertEquals(trialLimit, subscription.getTrialLimit());
        assertEquals(used, subscription.getTrialUsed());
    }

    @Test
    void should_return_premium_active() {
        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var plan = PlanType.PREMIUM;
        var status = SubscriptionStatus.ACTIVE;
        var expiresAt = Instant.now().plus(5, ChronoUnit.DAYS);
        var trialLimit = 4;
        var used = 2;

        Subscription subscription = Subscription.restore(
                id,
                userId,
                plan,
                status,
                expiresAt,
                trialLimit,
                used
        );

        assertTrue(subscription.isPremiumActive());
    }

    @Test
    void should_return_premium_inactive() {
        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var plan = PlanType.TRIAL;
        var status = SubscriptionStatus.ACTIVE;
        var expiresAt = Instant.now().plus(5, ChronoUnit.DAYS);
        var trialLimit = 4;
        var used = 2;

        Subscription subscription = Subscription.restore(
                id,
                userId,
                plan,
                status,
                expiresAt,
                trialLimit,
                used
        );

        assertFalse(subscription.isPremiumActive());
    }

    @Test
    void should_return_workout_available() {
        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var plan = PlanType.TRIAL;
        var status = SubscriptionStatus.ACTIVE;
        var trialLimit = 4;
        var used = 4;

        Subscription subscription = Subscription.restore(
                id,
                userId,
                plan,
                status,
                null,
                trialLimit,
                used
        );

        assertFalse(subscription.canWorkout());
    }

    @Test
    void should_return_workout_unavailable() {
        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var plan = PlanType.PREMIUM;
        var status = SubscriptionStatus.ACTIVE;
        var expiresAt = Instant.now().plus(5, ChronoUnit.DAYS);
        var trialLimit = 4;
        var used = 4;

        Subscription subscription = Subscription.restore(
                id,
                userId,
                plan,
                status,
                expiresAt,
                trialLimit,
                used
        );

        assertTrue(subscription.canWorkout());
    }

    @Test
    void should_consume_all_workouts() {
        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var plan = PlanType.TRIAL;
        var status = SubscriptionStatus.ACTIVE;
        var expiresAt = Instant.now().plus(5, ChronoUnit.DAYS);
        var trialLimit = 4;
        var used = 0;

        Subscription subscription = Subscription.restore(
                id,
                userId,
                plan,
                status,
                expiresAt,
                trialLimit,
                used
        );

        for (int i = 0; i < 4; i++) {
            subscription.consumeTrialWorkout();
        }

        assertEquals(4, subscription.getTrialUsed());
        assertEquals(SubscriptionStatus.EXPIRED, subscription.getStatus());
    }

    @Test
    void should_no_consume() {
        var id = UUID.randomUUID();
        var userId = new UserId("abc");
        var plan = PlanType.PREMIUM;
        var status = SubscriptionStatus.ACTIVE;
        var expiresAt = Instant.now().plus(5, ChronoUnit.DAYS);
        var trialLimit = 4;
        var used = 4;

        Subscription subscription = Subscription.restore(
                id,
                userId,
                plan,
                status,
                expiresAt,
                trialLimit,
                used
        );

        for (int i = 0; i < 100; i++) {
            subscription.consumeTrialWorkout();
        }

        assertEquals(SubscriptionStatus.ACTIVE, subscription.getStatus());
        assertTrue(subscription.canWorkout());
    }
}