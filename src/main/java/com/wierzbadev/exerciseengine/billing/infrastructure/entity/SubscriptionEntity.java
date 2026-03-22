package com.wierzbadev.exerciseengine.billing.infrastructure.entity;

import com.wierzbadev.exerciseengine.billing.domain.subscription.PlanType;
import com.wierzbadev.exerciseengine.billing.domain.subscription.SubscriptionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "subscriptions")
public class SubscriptionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "keycloak_id", nullable = false)
    private String keycloakId;

    @Enumerated(EnumType.STRING)
    @Column(name = "plan_type")
    private PlanType planType;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;

    private Instant expiresAt;

    private int trialLimit;
    private int trialUsed;


}
