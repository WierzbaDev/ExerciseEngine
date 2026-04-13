package com.wierzbadev.exerciseengine.terms.infrastructure.entity;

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
@Table(
        name = "terms_acceptances",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_terms_acceptances_user_terms",
                        columnNames = {
                                "keycloakId",
                                "termsId"
                        }
                )
        }
)
public class TermsAcceptanceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String keycloakId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "terms_id", nullable = false)
    private TermsEntity terms;

    private Instant acceptedAt;
}
