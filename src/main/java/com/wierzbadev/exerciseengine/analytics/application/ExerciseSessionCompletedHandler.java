package com.wierzbadev.exerciseengine.analytics.application;

import com.wierzbadev.exerciseengine.analytics.domain.ExerciseStat;
import com.wierzbadev.exerciseengine.analytics.domain.ExerciseStatRepository;
import com.wierzbadev.exerciseengine.common.shared.events.ExerciseSessionCompletedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExerciseSessionCompletedHandler {

    private final ExerciseStatRepository repository;

    @Transactional
    @EventListener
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
