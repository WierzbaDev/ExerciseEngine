package com.wierzbadev.exerciseengine.analytics.application;

import com.wierzbadev.exerciseengine.analytics.domain.ExerciseStat;
import com.wierzbadev.exerciseengine.analytics.domain.ExerciseStatRepository;
import com.wierzbadev.exerciseengine.common.shared.events.ExerciseSessionCompletedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExerciseSessionCompletedHandler {

    private final ExerciseStatRepository repository;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void handle(ExerciseSessionCompletedEvent event) {

        for (var set : event.sets()) {
            ExerciseStat stat = ExerciseStat.create(
                    event.keycloakId(),
                    event.exerciseDefinitionId(),
                    event.performedAt().toLocalDate(),
                    set.weight(),
                    set.reps()
            );

            log.info("Created stat: {} for {}", stat.getKeycloakId(), stat.getExerciseDefinitionId());

            repository.save(stat);
        }
    }
}
