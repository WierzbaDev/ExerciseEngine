package com.wierzbadev.exerciseengine.training.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.exercise.ExerciseException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.plan.PlanException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.progression.ProgressionException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.regression.RegressionException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.reps.RepsException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.rpe.RpeException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.schedule.ScheduleException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.session.SessionException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.template.PlanTemplateException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.userprofile.UserProfileException;
import com.wierzbadev.exerciseengine.training.domain.exceptions.weight.WeightException;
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

    @ExceptionHandler(ExerciseException.class)
    public ResponseEntity<?> exerciseExceptionHandler(ExerciseException ex) {

        HttpStatus status = switch (ex.getError()) {
            case EXERCISE_NAME_NOT_BLANK ->  HttpStatus.BAD_REQUEST;
            case EXERCISE_NOT_FOUND ->   HttpStatus.NOT_FOUND;
            default -> HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(PlanException.class)
    public ResponseEntity<?> planExceptionHandler(PlanException ex) {

        HttpStatus status = switch (ex.getError()) {
            case NO_FOUND_PLAN_FOR_USER, PLAN_TEMPLATE_NOT_FOUND -> HttpStatus.NOT_FOUND;
            case EXERCISE_ALREADY_EXISTS, EQUIPMENT_ALREADY_EXISTS -> HttpStatus.CONFLICT;
            case PREMIUM_REQUIRED_SUBSCRIPTION -> HttpStatus.FORBIDDEN;
            default -> HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(ProgressionException.class)
    public ResponseEntity<?> progressionExceptionHandler(ProgressionException ex) {

        HttpStatus status = switch (ex.getError()) {
            case UNKNOWN_PROGRESSION_TYPE ->  HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(RegressionException.class)
    public ResponseEntity<?> regressionExceptionHandler(RegressionException ex) {
        HttpStatus status = switch (ex.getError()) {
            case REGRESSION_RATIO_INVALID_RANGE ->  HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(RepsException.class)
    public ResponseEntity<?> repsExceptionHandler(RepsException ex) {
        HttpStatus status = switch (ex.getError()) {
            case NOT_NULL, INVALID_REPS_RANGE ->  HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(RpeException.class)
    public ResponseEntity<?> rpeExceptionHandler(RpeException ex) {
        HttpStatus status = switch (ex.getError()) {
            case RPE_INVALID_RANGE ->   HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(SessionException.class)
    public ResponseEntity<?> sessionExceptionHandler(SessionException ex) {
        HttpStatus status = switch (ex.getError()) {
            case INVALID_DAYS_RANGE,
                 CYCLE_LENGTH_TOO_LOW,
                 INVALID_MINUTES_RANGE,
                 MIN_MINUTES_HIGH_THAN_MAX,
                 SESSION_NOT_STARTED->   HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(WeightException.class)
    public ResponseEntity<?> weightExceptionHandler(WeightException ex) {
        HttpStatus status = switch (ex.getError()) {
            case WEIGHT_INVALID_RANGE ->   HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(UserProfileException.class)
    public ResponseEntity<?> userProfileExceptionHandler(UserProfileException ex) {
        HttpStatus status = switch (ex.getError()) {
            case USER_PROFILE_NOT_FOUND -> HttpStatus.NOT_FOUND;
            case USER_PROFILE_INVALID_DATE_OF_WEEK ->  HttpStatus.BAD_REQUEST;
            case USER_PROFILE_ALREADY_EXISTS ->  HttpStatus.CONFLICT;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(ScheduleException.class)
    public ResponseEntity<?> scheduleExceptionHandler(ScheduleException ex) {
        HttpStatus status = switch (ex.getError()) {
            case NOT_FOUND -> HttpStatus.NOT_FOUND;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }
}
