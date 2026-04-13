package com.wierzbadev.exerciseengine.training.infrastructure.controller.plantemplate;

import com.wierzbadev.exerciseengine.training.infrastructure.validators.TrainingPlanValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TrainingPlanValidator.class)
public @interface ValidTrainingPlan {
    String message() default "Invalid training plan";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
