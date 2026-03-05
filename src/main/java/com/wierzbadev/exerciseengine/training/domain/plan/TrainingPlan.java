package com.wierzbadev.exerciseengine.training.domain.plan;

import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.exceptions.exercise.ExerciseError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.exercise.ExerciseException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@AllArgsConstructor
public class TrainingPlan {
    private final Long id;
    private final String keycloakId;
    private final Long templateId;
    private final int currentWeek;
    private final int blockLength;
    private final Integer cycleLengthWeeks;
    private final List<Exercise> exercises;

    private boolean active;

    public void apply(ProgressionDecision decision, Exercise exercise) {

        switch (decision) {

            case INCREASE -> exercise.increase();

            case LOCAL_REGRESSION -> exercise.regress();

            case DELOAD -> exercises.forEach(e -> e.regress(0.1));

            case CHANGE_EXERCISE, MAINTAIN -> {
            }

        }
    }

    public void deactivate() {
        active = false;
    }

    public Exercise findExercise(Long exerciseId) {
        return exercises.stream()
                .filter(e -> e.getId().equals(exerciseId))
                .findFirst()
                .orElseThrow(() -> new ExerciseException(ExerciseError.EXERCISE_NOT_FOUND));
    }

    public static TrainingPlan createFromTemplate(
            String keycloakId,
            PlanTemplate template
    ) {

        List<Exercise> exercises = template.getExercises().stream()
                .map(te -> new Exercise(
                        null,
                        te.getExerciseDefinitionId(),
                        new Weight(0.0),
                        te.getRepRangeMin(),
                        te.getSets(),
                        te.getProgression(),
                        te.getIncrement(),
                        new Reps(1),
                        te.getRepRangeMin(),
                        te.getRepRangeMax()
                ))
                .collect(Collectors.toCollection(ArrayList::new));

        return new TrainingPlan(
                null,
                keycloakId,
                template.getId(),
                1,
                template.getCycleLengthWeeks().value(),
                null,
                exercises,
                true
        );
    }

    public void completeSession(
            Exercise exercise,
            ExerciseSession session,
            ProgressionDecision decision
    ) {
        exercise.updateFromSession(session);
        apply(decision, exercise);
    }

    public boolean isCompletedPlan() {
        return currentWeek >= cycleLengthWeeks;
    }
}
