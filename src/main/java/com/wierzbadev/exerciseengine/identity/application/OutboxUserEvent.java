package com.wierzbadev.exerciseengine.identity.application;

import com.fasterxml.jackson.databind.ObjectMapper;

public record OutboxUserEvent(
        Long aggregateId,
        String keycloakId,
        Object event,
        ObjectMapper mapper
) {
}
