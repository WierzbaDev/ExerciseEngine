package com.wierzbadev.exerciseengine.notifications.domain;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Notification {
    private final Long id;
    private final String keycloakId;
    private final String title;
    private final String message;
    private boolean read;
    private final LocalDateTime createdAt;

    public static Notification create(
            String keycloakId,
            String title,
            String message
    ) {
        return new Notification(
                null,
                keycloakId,
                title,
                message,
                false,
                LocalDateTime.now()
        );
    }
}
