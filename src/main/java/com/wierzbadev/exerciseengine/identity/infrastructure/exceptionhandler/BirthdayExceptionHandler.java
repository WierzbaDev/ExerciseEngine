package com.wierzbadev.exerciseengine.identity.infrastructure.exceptionhandler;

import com.wierzbadev.exerciseengine.common.shared.ErrorMessageFactory;
import com.wierzbadev.exerciseengine.common.shared.ErrorResponse;
import com.wierzbadev.exerciseengine.identity.domain.exception.birthday.DateOfBirthFutureException;
import com.wierzbadev.exerciseengine.identity.domain.exception.birthday.InvalidDateOfBirth;
import com.wierzbadev.exerciseengine.identity.domain.exception.birthday.UserTooYoungException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class BirthdayExceptionHandler {

    @ExceptionHandler(DateOfBirthFutureException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(DateOfBirthFutureException ex) {
        ErrorResponse response = ErrorMessageFactory.build(ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(InvalidDateOfBirth.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(InvalidDateOfBirth ex) {
        ErrorResponse response = ErrorMessageFactory.build(ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(UserTooYoungException.class)
    public ResponseEntity<ErrorResponse> exceptionHandler(UserTooYoungException ex) {
        ErrorResponse response = ErrorMessageFactory.build(ex);
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }
}
