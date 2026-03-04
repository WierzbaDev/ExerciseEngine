package com.wierzbadev.exerciseengine.terms.application.command;

public record CreateTermsCommand(
        int version,
        String content
) {
}
