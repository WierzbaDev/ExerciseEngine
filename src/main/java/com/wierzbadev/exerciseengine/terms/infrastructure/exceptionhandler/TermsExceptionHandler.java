package com.wierzbadev.exerciseengine.terms.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import com.wierzbadev.exerciseengine.terms.domain.exception.TermsNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class TermsExceptionHandler {

    @ExceptionHandler(TermsNotFoundException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(TermsNotFoundException ex) {
        ErrorResponse response = new ErrorResponse(
                "NOT_FOUND",
                ex.getMessage(),
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
