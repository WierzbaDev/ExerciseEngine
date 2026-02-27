package com.wierzbadev.exerciseengine.exercise.infrastructure.entity;

import com.wierzbadev.exerciseengine.exercise.domain.FailureType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "exercise_sets")
public class ExerciseSetEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double weight;
    private int reps;
    private double rpe;
    private boolean failed;

    @Enumerated(EnumType.STRING)
    private FailureType failureType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private ExerciseSessionEntity session;
}
