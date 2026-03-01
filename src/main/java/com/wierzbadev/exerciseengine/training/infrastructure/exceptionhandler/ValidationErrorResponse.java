package com.wierzbadev.exerciseengine.training.infrastructure.exceptionhandler;

import java.util.Map;

public record ValidationErrorResponse(
        String code,
        Map<String, String> errors
) {
}
