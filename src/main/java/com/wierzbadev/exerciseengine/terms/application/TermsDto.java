package com.wierzbadev.exerciseengine.terms.application;

import java.util.UUID;

public record TermsDto(
        UUID id,
        int version,
        String content
) {
}
