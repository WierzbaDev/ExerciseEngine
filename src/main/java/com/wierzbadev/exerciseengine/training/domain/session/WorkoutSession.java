package com.wierzbadev.exerciseengine.training.domain.session;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class WorkoutSession {

    private Long id;

    private String keycloakId;

    private int exercisesCompleted;
    private int exercisesTotal;

    private boolean completed;

    public void exerciseCompleted() {
        exercisesCompleted++;

        if (exercisesCompleted >= exercisesTotal) {
            completed = true;
        }
    }

    public static WorkoutSession start(
            String keycloakId,
            int exercisesTotal
    ) {
        return new WorkoutSession(
               null,
                keycloakId,
                0,
                exercisesTotal,
                false
        );
    }

    public static WorkoutSession restore(
            Long id,
            String keycloakId,
            int exercisesCompleted,
            int exercisesTotal,
            boolean completed
    ) {
        return new WorkoutSession(
                id,
                keycloakId,
                exercisesCompleted,
                exercisesTotal,
                completed
        );
    }
}
