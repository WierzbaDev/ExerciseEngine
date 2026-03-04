package com.wierzbadev.exerciseengine.terms.infrastructure.rest;

public record CreateTermsRequest(
        int version,
        String content
) {
}
