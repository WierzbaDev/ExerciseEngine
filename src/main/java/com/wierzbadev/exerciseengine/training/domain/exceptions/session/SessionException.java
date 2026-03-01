package com.wierzbadev.exerciseengine.training.domain.exceptions.session;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SessionException extends RuntimeException {
    private final SessionError error;
}
