package com.wierzbadev.exerciseengine.training.domain.exceptions.rpe;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RpeException extends RuntimeException {
    private final RpeError error;
}
