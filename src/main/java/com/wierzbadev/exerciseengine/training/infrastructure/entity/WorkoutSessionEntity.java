package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import com.wierzbadev.exerciseengine.training.domain.session.WorkoutStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "workout_sessions")
public class WorkoutSessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String keycloakId;

    private int dayIndex;

    @Enumerated(EnumType.STRING)
    private WorkoutStatus status;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @OneToMany(
            mappedBy = "workoutSession",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ExerciseSessionEntity> exerciseSessions = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_plan_id")
    private TrainingPlanEntity trainingPlan;
}
