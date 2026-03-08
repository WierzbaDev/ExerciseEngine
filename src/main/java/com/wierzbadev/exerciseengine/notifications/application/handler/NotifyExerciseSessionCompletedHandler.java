package com.wierzbadev.exerciseengine.notifications.application.handler;

import com.wierzbadev.exerciseengine.common.shared.events.WorkoutCompletedEvent;
import com.wierzbadev.exerciseengine.notifications.application.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotifyExerciseSessionCompletedHandler {

    private final NotificationService notificationService;

    @EventListener
    public void handle(WorkoutCompletedEvent event) {
        notificationService.create(
                event.keycloakId(),
                "Workout completed \uD83D\uDCAA",
                "Nice work! You're getting stronger every session."
        );

        log.info("Send notification {} for {}", event.getClass().getSimpleName(), event.keycloakId());
    }
}
