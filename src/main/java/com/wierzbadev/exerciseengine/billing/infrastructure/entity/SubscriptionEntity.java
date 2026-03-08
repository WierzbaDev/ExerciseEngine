package com.wierzbadev.exerciseengine.billing.infrastructure.entity;

import com.wierzbadev.exerciseengine.billing.domain.subscription.PlanType;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "subscriptions")
public class SubscriptionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String keycloakId;

    @Enumerated(EnumType.STRING)
    private PlanType planType;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;

    private Instant expiresAt;

    private int trialLimit;
    private int trialUsed;


}
