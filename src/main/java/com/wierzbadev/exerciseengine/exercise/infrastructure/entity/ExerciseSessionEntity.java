package com.wierzbadev.exerciseengine.exercise.infrastructure.entity;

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
@Table
public class ExerciseSessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long exerciseStateId;

    private LocalDateTime performedAt;

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL)
    private List<ExerciseSetEntity> sets = new ArrayList<>();
}
