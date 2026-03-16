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
@Table(name = "template_workout_days")
public class TemplateWorkoutDayEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int dayIndex;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_template_id")
    private PlanTemplateEntity planTemplate;

    @OneToMany(
            mappedBy = "workoutDay",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<TemplateExerciseEntity> exercises = new ArrayList<>();
}
