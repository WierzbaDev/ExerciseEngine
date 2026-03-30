package com.wierzbadev.exerciseengine.training.infrastructure.controller.plantemplate;

import com.wierzbadev.exerciseengine.training.application.trainingplan.command.CreateTemplateWorkoutDay;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.Set;

@ValidTrainingPlan
public record CreateTrainingPlanRequest(
        @NotBlank(message = "Name must not be empty")
        @Size(min = 2, max = 100)
        String name,

        @NotNull(message = "Goal must not be null")
        TrainingGoal goal,

        @NotNull(message = "Experience level must not be null")
        ExperienceLevel level,

        @NotNull(message = "Fatigue profile must not be null")
        FatigueProfile profile,

        @NotNull(message = "Split type must not be null")
        SplitType splitType,

        @NotNull(message = "Session per week must not be null")
        int sessionPerWeek,

        @NotNull(message = "Min minutes must not be null")
        int minMinutes,

        @NotNull(message = "Max minutes must not be null")
        int maxMinutes,

        @NotNull(message = "Cycle length weeks must not be null")
        int cycleLengthWeeks,

        Set<EquipmentType> requiredEquipments,
        
        @Size(min = 2, max = 7)
        List<CreateTemplateWorkoutDay> days
) {
}
