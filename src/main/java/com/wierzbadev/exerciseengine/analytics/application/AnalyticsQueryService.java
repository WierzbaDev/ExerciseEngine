package com.wierzbadev.exerciseengine.analytics.application;

import com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.jpa.JpaExerciseStatRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AnalyticsQueryService {

    private final JpaExerciseStatRepository repository;

    public List<ExerciseProgressionDto> getExerciseProgress(
            String keycloakId,
            Long exerciseId,
            int days
    ) {
        LocalDate from = LocalDate.now().minusDays(days);

        log.info("Getting exercise progression for {} from {}", keycloakId, from);

        return repository.findProgress(keycloakId, exerciseId, from);
    }
}
