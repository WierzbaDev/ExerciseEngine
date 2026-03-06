package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_profiles")
public class UserProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String keycloakId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TrainingGoal goal;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ExperienceLevel level;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private FatigueProfile profile;

    @Column(nullable = false)
    private int daysPerWeek;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "user_profile_equipments",
            joinColumns = @JoinColumn(
                    name = "user_profile_id"
            )
    )
    @Column(name = "equipment")
    @Enumerated(EnumType.STRING)
    private Set<EquipmentType> availableEquipments;

    @Embedded
    private SessionDurationRangeEmbeddable durationRange;
}
