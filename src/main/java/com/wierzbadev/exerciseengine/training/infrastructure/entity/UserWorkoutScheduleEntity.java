package com.wierzbadev.exerciseengine.training.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_workout_schedules")
public class UserWorkoutScheduleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String keycloakId;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "user_workout_schedule_days",
            joinColumns = {
                    @JoinColumn(name = "schedule_id")
            }
    )
    @Column(name = "training_day")
    @Enumerated(EnumType.STRING)
    private Set<DayOfWeek> days;
}
