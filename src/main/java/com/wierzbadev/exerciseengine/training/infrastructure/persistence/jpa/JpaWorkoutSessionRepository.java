package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.schedule.WeeklyProgressDto;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSession;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutStatus;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.WorkoutSessionMapper;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringWorkoutSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaWorkoutSessionRepository implements WorkoutSessionRepository {

    private final SpringWorkoutSessionRepository repository;
    private final WorkoutSessionMapper mapper;

    @Override
    public WorkoutSession save(WorkoutSession session) {
        var result = repository.save(mapper.toEntity(session));
        return mapper.toDomain(result);
    }

    @Override
    public Optional<WorkoutSession> findActiveSessionByKeycloakId(String keycloakId) {
        return repository.findByKeycloakIdAndStatus(keycloakId, WorkoutStatus.ACTIVE)
                .map(mapper::toDomain);
    }

    @Override
    public WeeklyProgressDto getWeeklyProgressByKeycloakId(String keycloakId) {
        LocalDate today = LocalDate.now();
        LocalDate startOfWeek = today.with(DayOfWeek.MONDAY);

        LocalDateTime start = startOfWeek.atStartOfDay();
        LocalDateTime end = start.plusDays(7);

        int completed = (int) repository.countCompletedThisWeek(
                keycloakId,
                start,
                end
        );

        int target = repository.findTargetSessionsPerWeek(keycloakId)
                .orElse(0);

        completed = Math.min(completed, target);

        return new WeeklyProgressDto(completed, target);
    }
}
