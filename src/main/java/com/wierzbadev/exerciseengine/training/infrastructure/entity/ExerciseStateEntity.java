package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "exercise_states")
public class ExerciseStateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exercise_definition_id", nullable = false)
    private ExerciseDefinitionEntity exerciseDefinition;

    private int dayIndex;

    private int sets;

    private double currentLoad;
    private int currentReps;

    private double incrementWeight;
    private int repsIncrement;

    private int repRangeMin;
    private int repRangeMax;

    private String progressionType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_plan_id")
    private TrainingPlanEntity trainingPlan;
}
