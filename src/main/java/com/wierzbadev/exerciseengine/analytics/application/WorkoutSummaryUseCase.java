package com.wierzbadev.exerciseengine.analytics.application;

import com.wierzbadev.exerciseengine.analytics.application.response.PersonalRecordsView;
import com.wierzbadev.exerciseengine.analytics.application.response.WorkoutSummaryResponse;
import com.wierzbadev.exerciseengine.analytics.domain.UserStats;
import com.wierzbadev.exerciseengine.analytics.domain.UserStatsRepository;
import com.wierzbadev.exerciseengine.analytics.domain.vo.Streak;
import com.wierzbadev.exerciseengine.training.application.port.ExerciseDefinitionNamePort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkoutSummaryUseCase {

    private final UserStatsRepository statsRepository;
    private final PersonalRecordsQuery query;
    private final ExerciseDefinitionNamePort namePort;

    public WorkoutSummaryResponse execute(String keycloakId) {

        log.info("Workout summary using keycloak id {}", keycloakId);

        List<PersonalRecords> personalRecords = query.getTodayPR(keycloakId);

        log.info("Retrieved personal records {}", personalRecords);

        Set<Long> ids = personalRecords.stream()
                .map(PersonalRecords::definitionId)
                .collect(Collectors.toSet());

        log.info("Extracted id from personal records {}", ids);

        Map<Long, String> exerciseDefinitions = namePort.getExerciseDefinitionNames(ids);

        log.info("Received exercise definitions {}", exerciseDefinitions);

        List<PersonalRecordsView> recordsView = personalRecords.stream()
                .map(p -> {
                   String name = exerciseDefinitions.get(p.definitionId());

                   return new PersonalRecordsView(
                           name,
                           p.definitionId(),
                           p.pr()
                   );
                })
                .toList();

        int streak = statsRepository.findByKeycloakId(keycloakId)
                .map(UserStats::getCurrentStreak)
                .orElse(Streak.zero())
                .value();

        return new WorkoutSummaryResponse(
                streak,
                recordsView
        );
    }
}
