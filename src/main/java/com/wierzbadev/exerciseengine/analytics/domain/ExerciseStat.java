package com.wierzbadev.exerciseengine.analytics.domain;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ExerciseStat {
    private final Long id;
    private final String keycloakId;
    private final Long exerciseDefinitionId;
    private final LocalDate date;
    private final double weight;
    private final int reps;
    private Double volume;

    private void calculateVolume() {
        volume = weight * reps;
    }

    public static ExerciseStat create(
            String keycloakId,
            Long exerciseDefinitionId,
            LocalDate date,
            double weight,
            int reps
            ) {
        ExerciseStat stat = new ExerciseStat(
                null,
                keycloakId,
                exerciseDefinitionId,
                date,
                weight,
                reps,
                null
        );

        stat.calculateVolume();

        return stat;
    }

    public static ExerciseStat restore(
            Long id,
            String keycloakId,
            Long exerciseDefinitionId,
            LocalDate date,
            double weight,
            int reps,
            double volume
    ) {
        return new ExerciseStat(
                id,
                keycloakId,
                exerciseDefinitionId,
                date,
                weight,
                reps,
                volume
        );
    }
}
