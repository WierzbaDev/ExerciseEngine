package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSession;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutSessionRepository;
import com.wierzbadev.exerciseengine.training.domain.session.WorkoutStatus;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.WorkoutSessionMapper;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringWorkoutSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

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
}
