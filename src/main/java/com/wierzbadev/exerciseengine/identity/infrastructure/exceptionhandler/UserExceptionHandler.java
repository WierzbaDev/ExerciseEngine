package com.wierzbadev.exerciseengine.identity.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import com.wierzbadev.exerciseengine.identity.domain.exception.user.UserException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class UserExceptionHandler {

    @ExceptionHandler(UserException.class)
    public ResponseEntity<ErrorResponse> handleUserException(UserException ex) {

        HttpStatus status = switch (ex.getError()) {
            case USER_NOT_FOUND -> HttpStatus.NOT_FOUND;
            case USERNAME_ALREADY_EXISTS, ACCOUNT_ALREADY_COMPLETED -> HttpStatus.CONFLICT;
        };

        ErrorResponse response = new ErrorResponse(
                ex.getError().name(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }
}
