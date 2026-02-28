package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "plan_templates")
public class PlanTemplateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private TrainingGoal goal;

    private int sessionsPerWeek;

    @OneToMany(
            mappedBy = "planTemplate",
            cascade = CascadeType.ALL
    )
    private List<TemplateExerciseEntity> exercises;
}
