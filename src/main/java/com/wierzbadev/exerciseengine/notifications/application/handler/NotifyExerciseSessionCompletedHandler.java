package com.wierzbadev.exerciseengine.notifications.application.handler;

import com.wierzbadev.exerciseengine.common.shared.events.WorkoutCompletedEvent;
import com.wierzbadev.exerciseengine.notifications.application.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotifyExerciseSessionCompletedHandler {

    private final NotificationService notificationService;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(WorkoutCompletedEvent event) {
        notificationService.create(
                event.keycloakId(),
                "Workout completed \uD83D\uDCAA",
                "Nice work! You're getting stronger every session."
        );

        log.info("Send notification {} for {}", event.getClass().getSimpleName(), event.keycloakId());
    }
}
