package com.wierzbadev.exerciseengine.training.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.template.PlanTemplateException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TrainingExceptionHandler {

    @ExceptionHandler(PlanTemplateException.class)
    public ResponseEntity<?> planTemplateExceptionHandler(PlanTemplateException ex) {
        return switch (ex.getError()) {
            case NOT_FOUND ->  ResponseEntity.notFound().build();
            case PLAN_TEMPLATE_NAME_NOT_BLANK -> ResponseEntity.badRequest().build();
            default -> ResponseEntity.status(422).build();
        };
    }

    @ExceptionHandler(ExerciseDefinitionException.class)
    public ResponseEntity<?> exerciseDefinitionExceptionHandler(ExerciseDefinitionException ex) {
        return switch (ex.getError()) {
            case PRIMARY_EQUALS_SECONDARY ->  ResponseEntity.badRequest().build();
            case NOT_FOUND ->   ResponseEntity.notFound().build();
            default -> ResponseEntity.status(422).build();
        };
    }
}
