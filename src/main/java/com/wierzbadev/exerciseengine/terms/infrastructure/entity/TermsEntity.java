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
@Table(name = "terms")
public class TermsEntity {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private int version;

    @Lob
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(nullable = false)
    private Instant effectiveFrom;
}
