package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "training_plans")

/*
CREATE UNIQUE INDEX unique_active_plan_per_user
ON training_plan(keycloak_id)
WHERE active = true;
 */

public class TrainingPlanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String keycloakId;

    private int sessionsPerWeek;

    private int currentWeek;
    private int blockLength;

    private int workoutsCompletedInWeek;

    private boolean active;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_template_id", nullable = false)
    private PlanTemplateEntity template;

    @OneToMany(
            mappedBy = "trainingPlan",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<ExerciseStateEntity> exercises = new ArrayList<>();
}
