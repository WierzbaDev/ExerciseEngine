package com.wierzbadev.exerciseengine.billing.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.billing.domain.subscription.exception.SubscriptionException;
import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class SubscriptionExceptionHandler {

    @ExceptionHandler(SubscriptionException.class)
    public ResponseEntity<?> exceptionHandler(SubscriptionException ex) {

        HttpStatus status = switch (ex.getError()) {
            case NOT_FOUND ->  HttpStatus.NOT_FOUND;
        };

        ErrorResponse response = new ErrorResponse(
                    status.getClass().getSimpleName(),
                    ex.getMessage(),
                    Instant.now()
                );

        return ResponseEntity.status(status).body(response);
    }
}
