package com.wierzbadev.exerciseengine.billing.infrastructure.entity;

import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.PaymentStatus;
import com.wierzbadev.exerciseengine.billing.domain.payment.valueobject.Provider;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "payment_transactions")
public class PaymentTransactionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String keycloakId;

    @Enumerated(EnumType.STRING)
    private Provider provider;

    private String productId;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private String providerTransactionId;

    private Instant createdAt;
}
