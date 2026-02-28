package com.wierzbadev.exerciseengine.training.infrastructure.exceptionhandler;

import java.time.Instant;

public record ErrorResponse(
        String code,
        String message,
        Instant timestamp
) {
}
