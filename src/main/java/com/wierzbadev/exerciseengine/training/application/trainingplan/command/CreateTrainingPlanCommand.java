package com.wierzbadev.exerciseengine.training.application.trainingplan.command;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;

import java.util.List;
import java.util.Set;

public record CreateTrainingPlanCommand(
        String name,
        TrainingGoal goal,
        ExperienceLevel level,
        FatigueProfile profile,
        SplitType splitType,
        int sessionPerWeek,
        int minMinutes,
        int maxMinutes,
        int cycleLengthWeeks,
        Set<EquipmentType> requiredEquipments,
        List<CreateTemplateExerciseCommand> exercises
) {
}
