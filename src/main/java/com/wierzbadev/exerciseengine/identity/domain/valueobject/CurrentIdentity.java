package com.wierzbadev.exerciseengine.identity.domain.valueobject;

import java.time.LocalDate;

public record CurrentIdentity(
        String keycloakId,
        String email,
        String username,
        LocalDate dateOfBirth
) {
}
