package com.wierzbadev.exerciseengine.training.domain.plan;

import com.wierzbadev.exerciseengine.training.domain.decision.ProgressionDecision;
import com.wierzbadev.exerciseengine.training.domain.exceptions.exercise.ExerciseError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.exercise.ExerciseException;
import com.wierzbadev.exerciseengine.training.domain.session.ExerciseSession;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.TemplateWorkoutDay;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
@AllArgsConstructor
public class TrainingPlan {

    private final Long id;
    private final String keycloakId;
    private final Long templateId;

    private int currentWeek;

    private final int sessionsPerWeek;
    private final int blockLength;
    private final Integer cycleLengthWeeks;

    private int workoutsCompletedInWeek;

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
                .orElseThrow(() ->
                        new ExerciseException(ExerciseError.EXERCISE_NOT_FOUND));
    }

    public List<Exercise> exercisesForDay(int dayIndex) {
        System.out.println("size"+exercises.size());
        return exercises.stream()
                .filter(e -> e.getDayIndex() == dayIndex)
                .toList();
    }

    public static TrainingPlan createFromTemplate(
            String keycloakId,
            PlanTemplate template,
            int sessionsPerWeek
    ) {

        List<Exercise> exercises = new ArrayList<>();

        for (TemplateWorkoutDay day : template.getWorkoutDays()) {

            day.getExercises().forEach(te -> {

                Exercise exercise = new Exercise(
                        null,
                        te.getExerciseDefinitionId(),
                        day.getDayIndex(),
                        new Weight(0.0),
                        te.getRepRangeMin(),
                        te.getSets(),
                        te.getProgression(),
                        te.getIncrement(),
                        new Reps(1),
                        te.getRepRangeMin(),
                        te.getRepRangeMax()
                );

                exercises.add(exercise);

            System.out.println("Add exercise " + te.getExerciseDefinitionId() + "tp day Index: " + day.getDayIndex());
            });

        }

        return new TrainingPlan(
                null,
                keycloakId,
                template.getId(),
                0, // currentWeek
                sessionsPerWeek,
                template.getCycleLengthWeeks().value(), // blockLength
                template.getCycleLengthWeeks().value(), // cycleLengthWeeks
                0, // workoutsCompletedInWeek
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

        if (cycleLengthWeeks == null) {
            return false;
        }

        return currentWeek >= cycleLengthWeeks;
    }

    public void workoutCompleted() {
        workoutsCompletedInWeek++;

        if (workoutsCompletedInWeek >= sessionsPerWeek) {
            workoutsCompletedInWeek = 0;

            if (cycleLengthWeeks == null || currentWeek < cycleLengthWeeks) {
                currentWeek++;
            }
        }
    }
}