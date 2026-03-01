package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExerciseType;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.MuscleGroup;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "exercise_definitions")
public class ExerciseDefinitionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private MuscleGroup primaryGroup;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "exercise_secondary_groups",
            joinColumns = @JoinColumn(name = "exercise_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "muscle_group")
    private Set<MuscleGroup> secondaryGroups;

    @Enumerated(EnumType.STRING)
    private ExerciseType type;
}
