package com.wierzbadev.exerciseengine.notifications.application.handler;

import com.wierzbadev.exerciseengine.notifications.application.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotifyExerciseSessionCompletedHandler {

    private final NotificationService notificationService;

    @EventListener
    public void handle(String id) {
        notificationService.create(
                id,
                "title...",
                "message..."
        );
    }
}
