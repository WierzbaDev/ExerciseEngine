package com.wierzbadev.exerciseengine.training.infrastructure.validators;

import com.wierzbadev.exerciseengine.training.application.trainingplan.command.CreateTemplateWorkoutDay;
import com.wierzbadev.exerciseengine.training.infrastructure.controller.plantemplate.CreateTrainingPlanRequest;
import com.wierzbadev.exerciseengine.training.infrastructure.controller.plantemplate.ValidTrainingPlan;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Set;
import java.util.stream.Collectors;

public class TrainingPlanValidator implements ConstraintValidator<ValidTrainingPlan, CreateTrainingPlanRequest> {

    @Override
    public boolean isValid(CreateTrainingPlanRequest request, ConstraintValidatorContext ctx) {

        if (request.days() == null) return true;

        boolean valid = true;

        Set<Integer> indexes = request.days().stream()
                .map(CreateTemplateWorkoutDay::dayIndex)
                .collect(Collectors.toSet());

        if (indexes.size() != request.days().size()) {
            ctx.disableDefaultConstraintViolation();
            ctx.buildConstraintViolationWithTemplate("dayIndex must be unique")
                    .addPropertyNode("days")
                    .addConstraintViolation();
            valid = false;
        }

        if (request.sessionPerWeek() != request.days().size()) {
            ctx.disableDefaultConstraintViolation();
            ctx.buildConstraintViolationWithTemplate("sessionsPerWeek must match number of days")
                    .addPropertyNode("sessionsPerWeek")
                    .addConstraintViolation();
            valid = false;
        }

        return valid;
    }
}
