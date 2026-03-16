package com.wierzbadev.exerciseengine.training.domain.template;

import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class TemplateWorkoutDay {

    private final Long id;
    private final String name;
    private final int dayIndex;

    private final List<TemplateExercise> exercises;

    public static TemplateWorkoutDay create(int dayIndex, String name) {
        return new TemplateWorkoutDay(
                null,
                name,
                dayIndex
        );
    }

    public TemplateWorkoutDay(Long id, String name, int dayIndex) {
        this.id = id;
        this.name = name;
        this.dayIndex = dayIndex;
        this.exercises = new ArrayList<>();
    }

    public void addExercise(TemplateExercise exercise) {

        boolean duplicate =
                exercises.stream()
                        .anyMatch(e ->
                                e.getExerciseDefinitionId()
                                        .equals(exercise.getExerciseDefinitionId()));

        if (duplicate) {
            throw new PlanException(PlanError.EXERCISE_ALREADY_EXISTS);
        }

        exercises.add(exercise);
    }

    public List<TemplateExercise> getExercises() {
        return List.copyOf(exercises);
    }
}