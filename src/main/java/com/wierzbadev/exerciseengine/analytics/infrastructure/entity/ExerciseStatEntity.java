package com.wierzbadev.exerciseengine.analytics.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "exercise_stats")
public class ExerciseStatEntity {
    // TODO
    // create index at user_id, definition_id and date

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String keycloakId;

    @Column(nullable = false)
    private Long exerciseDefinitionId;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private double weight;

    @Column(nullable = false)
    private int reps;

    @Column(nullable = false)
    private double volume;
}
