package com.wierzbadev.exerciseengine.training.domain.template;

import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@AllArgsConstructor
public class PlanTemplate {
    private final Long id;
    private final PlanTemplateName name;

    private final TrainingGoal goal;
    private final ExperienceLevel level;
    private final FatigueProfile fatigue;
    private final SplitType splitType;


    private final SessionPerWeek sessionPerWeek;
    private final SessionDurationRange sessionDuration;
    private final CycleLengthWeeks cycleLengthWeeks;

    private Set<EquipmentType> requiredEquipments;
    private List<TemplateExercise> exercises;

    public static PlanTemplate create(
            String name,
            TrainingGoal goal,
            ExperienceLevel level,
            FatigueProfile profile,
            SplitType splitType,
            int sessionPerWeek,
            int minMinutes,
            int maxMinutes,
            int cycleLengthWeeks
    ) {
        return new PlanTemplate(
                null,
                new PlanTemplateName(name),
                goal,
                level,
                profile,
                splitType,
                new SessionPerWeek(sessionPerWeek),
                new SessionDurationRange(
                        minMinutes,
                        maxMinutes
                ),
                new CycleLengthWeeks(cycleLengthWeeks),
                new HashSet<>(),
                new ArrayList<>()
        );
    }

    public void addExercise(TemplateExercise exercise) {

        boolean duplicate = exercises.stream()
                        .anyMatch(e ->
                                e.getExerciseDefinitionId().equals(exercise.getExerciseDefinitionId())
                        );

        if (duplicate) {
            throw new PlanException(PlanError.EXERCISE_ALREADY_EXISTS);
        }

        exercises.add(exercise);
    }

    public List<TemplateExercise> getExercises() {
        return List.copyOf(exercises);
    }

    public void addRequiredEquipment(EquipmentType equipment) {
        if (requiredEquipments.contains(equipment)) {
            throw new PlanException(PlanError.EQUIPMENT_ALREADY_EXISTS);
        }

        requiredEquipments.add(equipment);
    }
}
