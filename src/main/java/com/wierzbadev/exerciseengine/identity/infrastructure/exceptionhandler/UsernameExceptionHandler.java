package com.wierzbadev.exerciseengine.identity.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.common.shared.ErrorMessageFactory;
import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import com.wierzbadev.exerciseengine.identity.domain.exception.username.EmptyValueUsernameException;
import com.wierzbadev.exerciseengine.identity.domain.exception.username.InvalidLengthUsernameException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class UsernameExceptionHandler {

    @ExceptionHandler(EmptyValueUsernameException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(EmptyValueUsernameException ex) {
        ErrorResponse response = ErrorMessageFactory.build(ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(InvalidLengthUsernameException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(InvalidLengthUsernameException ex) {
        ErrorResponse response = ErrorMessageFactory.build(ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}