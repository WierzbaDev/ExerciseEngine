package com.wierzbadev.exerciseengine.training.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.template.PlanTemplateException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class TrainingExceptionHandler {

    @ExceptionHandler(PlanTemplateException.class)
    public ResponseEntity<?> planTemplateExceptionHandler(PlanTemplateException ex) {

        HttpStatus status = switch (ex.getError()) {
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
            case PLAN_TEMPLATE_NAME_NOT_BLANK -> HttpStatus.BAD_REQUEST;
            default -> HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(ExerciseDefinitionException.class)
    public ResponseEntity<?> exerciseDefinitionExceptionHandler(ExerciseDefinitionException ex) {

        HttpStatus status = switch (ex.getError()) {
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
            case PRIMARY_EQUALS_SECONDARY ->  HttpStatus.BAD_REQUEST;
            default -> HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }
}
