package com.wierzbadev.exerciseengine.identity.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.common.shared.ErrorMessageFactory;
import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import com.wierzbadev.exerciseengine.identity.domain.exception.email.InvalidEmailException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmailExceptionHandler {

    @ExceptionHandler(InvalidEmailException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(InvalidEmailException ex) {
        ErrorResponse response = ErrorMessageFactory.build(ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
