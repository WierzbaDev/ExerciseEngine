package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;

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

    @Enumerated(EnumType.STRING)
    private TrainingGoal goal;

    @Enumerated(EnumType.STRING)
    private ExperienceLevel level;

    @Enumerated(EnumType.STRING)
    private FatigueProfile fatigue;

    @Enumerated(EnumType.STRING)
    private SplitType splitType;

    private int sessionsPerWeek;

    @Embedded
    private SessionDurationRangeEmbeddable sessionDuration;

    private int cycleLengthWeeks;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "plan_template_equipments",
            joinColumns = @JoinColumn(
                    name = "plan_template_id"
            )
    )
    @Column(name = "equipment")
    @Enumerated(EnumType.STRING)
    private Set<EquipmentType> requiredEquipments;

    @OneToMany(
            mappedBy = "planTemplate",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<TemplateWorkoutDayEntity> workoutDays;
}
