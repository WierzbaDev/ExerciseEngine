package com.wierzbadev.exerciseengine.billing.infrastructure.entity;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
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
@Table(name = "payment_transactions")
public class PaymentTransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String keycloakId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Provider provider;

    private String productId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Column(nullable = false, unique = true)
    private String providerTransactionId;

    private Instant expiryAt;
    private Integer paymentState;

    private Instant createdAt;
    private Instant updatedAt;
}
