package com.wierzbadev.exerciseengine.identity.domain.valueobject;

public record CurrentIdentity(
        String keycloakId,
        String email
) {
}
