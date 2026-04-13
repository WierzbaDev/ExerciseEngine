package com.wierzbadev.exerciseengine.billing.application.entitlement;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.UserId;
import com.wierzbadev.exerciseengine.billing.domain.subscription.PlanType;
import com.wierzbadev.exerciseengine.billing.domain.subscription.Subscription;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionRepository;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionStatus;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntitlementServiceTest {

    @Mock
    private SubscriptionRepository repository;

    @InjectMocks
    private EntitlementService service;

    @ParameterizedTest
    @MethodSource("canWorkoutCaseStream")
    void should_check_if_user_can_workout(Sub tt) {

        var userId = new UserId("abv");

        Subscription subscription = Subscription.restore(
                UUID.randomUUID(),
                userId,
                tt.planType,
                tt.status,
                tt.expiresAt,
                tt.trialLimit,
                tt.trialUsed
        );

        when(repository.findByUserId(userId)).thenReturn(Optional.of(subscription));

        var result = service.canWorkout("abv");

        assertEquals(tt.expected, result);
    }

    record Sub(
            String name,
            PlanType planType,
            SubscriptionStatus status,
            Instant expiresAt,
            int trialLimit,
            int trialUsed,
            boolean expected
    ) {}

    static Stream<Sub> canWorkoutCaseStream() {
        return Stream.of(
                new Sub(
                        "",
                        PlanType.PREMIUM,
                        SubscriptionStatus.ACTIVE,
                        Instant.now().plus(1, ChronoUnit.DAYS),
                        4,
                        4,
                        true
                ),
                new Sub(
                        "",
                        PlanType.PREMIUM,
                        SubscriptionStatus.ACTIVE,
                        Instant.now().minus(1, ChronoUnit.DAYS),
                        4,
                        4,
                        false
                ),
                new Sub(
                        "",
                        PlanType.TRIAL,
                        SubscriptionStatus.EXPIRED,
                        null,
                        4,
                        4,
                        false
                ),
                new Sub(
                        "",
                        PlanType.TRIAL,
                        SubscriptionStatus.EXPIRED,
                        null,
                        4,
                        3,
                        true
                )
        );
    }

    @ParameterizedTest
    @MethodSource("isPremiumCaseStream")
    void should_check_if_is_premium(Sub tt) {
        var userId = new UserId("abv");

        Subscription subscription = Subscription.restore(
                UUID.randomUUID(),
                userId,
                tt.planType,
                tt.status,
                tt.expiresAt,
                tt.trialLimit,
                tt.trialUsed
        );

        when(repository.findByUserId(userId)).thenReturn(Optional.of(subscription));


        var result = service.isPremium("abv");

        assertEquals(tt.expected, result);
    }

    static Stream<Sub> isPremiumCaseStream() {
        return Stream.of(
                new Sub(
                        "",
                        PlanType.PREMIUM,
                        SubscriptionStatus.ACTIVE,
                        Instant.now().plus(1, ChronoUnit.DAYS),
                        4,
                        4,
                        true
                ),
                new Sub(
                        "",
                        PlanType.PREMIUM,
                        SubscriptionStatus.ACTIVE,
                        Instant.now().minus(1, ChronoUnit.DAYS),
                        4,
                        4,
                        false
                ),
                new Sub(
                        "",
                        PlanType.PREMIUM,
                        SubscriptionStatus.EXPIRED,
                        Instant.now().plus(1, ChronoUnit.DAYS),
                        4,
                        4,
                        false
                ),
                new Sub(
                        "",
                        PlanType.PREMIUM,
                        SubscriptionStatus.EXPIRED,
                        Instant.now().minus(1, ChronoUnit.DAYS),
                        4,
                        4,
                        false
                ),
                new Sub(
                        "trial plan, sub active and not expired",
                        PlanType.TRIAL,
                        SubscriptionStatus.ACTIVE,
                        Instant.now().plus(1, ChronoUnit.DAYS),
                        4,
                        4,
                        false
                )
        );
    }
}