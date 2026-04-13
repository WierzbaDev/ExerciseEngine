package com.wierzbadev.exerciseengine.analytics.application;

import com.wierzbadev.exerciseengine.analytics.domain.UserStats;
import com.wierzbadev.exerciseengine.analytics.domain.UserStatsRepository;
import com.wierzbadev.exerciseengine.common.shared.events.WorkoutCompletedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class WorkoutStreakHandler {
    private final UserStatsRepository repository;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(WorkoutCompletedEvent event) {

        log.info("Received workout completed event: {}", event);
        var id = event.keycloakId();

        UserStats stats = repository.findByKeycloakId(id)
                .orElseGet(() -> UserStats.create(id));

        stats.registerWorkout(LocalDate.now());
        log.info("Update UserStats: {}", stats.getCurrentStreak());

        repository.save(stats);

        log.warn("Saved UserStats for keycloakId: {}", id);
    }
}
