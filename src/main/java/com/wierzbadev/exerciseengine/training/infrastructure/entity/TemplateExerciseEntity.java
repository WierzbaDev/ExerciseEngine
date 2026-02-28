package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ProgressionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "template_exercises")
public class TemplateExerciseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int repRangeMin;
    private int repRangeMax;

    private ProgressionType progressionType;

    private double increment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_template_id")
    private PlanTemplateEntity planTemplate;
}
