package com.wierzbadev.exerciseengine.billing.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.billing.domain.payment.exception.PaymentException;
import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class PaymentSubscriptionHandler {

    @ExceptionHandler(PaymentException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(PaymentException ex) {
        HttpStatus status = switch (ex.getError()) {
            case INVALID_PAYMENT ->  HttpStatus.BAD_REQUEST;
        };

        ErrorResponse response = new ErrorResponse(
                status.getClass().getSimpleName(),
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(status).body(response);
    }
}
