package com.wierzbadev.exerciseengine.identity.application.command;

import java.time.LocalDate;

public record CompleteProfileCommand(
        String username,
        LocalDate dateOfBirth
) {
}
