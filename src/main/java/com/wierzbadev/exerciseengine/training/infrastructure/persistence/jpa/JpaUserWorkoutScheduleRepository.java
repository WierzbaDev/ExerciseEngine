package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.schedule.UserWorkoutSchedule;
import com.wierzbadev.exerciseengine.training.domain.schedule.UserWorkoutScheduleRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.UserWorkoutScheduleMapper;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringUserWorkoutScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaUserWorkoutScheduleRepository implements UserWorkoutScheduleRepository {

    private final SpringUserWorkoutScheduleRepository repository;
    private final UserWorkoutScheduleMapper mapper;

    @Override
    public void save(UserWorkoutSchedule schedule) {
        repository.save(mapper.toEntity(schedule));
    }

    @Override
    public Optional<UserWorkoutSchedule> findByKeycloakId(String keycloakId) {
        return repository.findByKeycloakId(keycloakId)
                .map(mapper::toDomain);
    }

    @Override
    public boolean existsByKeycloakId(String keycloakId) {
        return repository.existsByKeycloakId(keycloakId);
    }
}
