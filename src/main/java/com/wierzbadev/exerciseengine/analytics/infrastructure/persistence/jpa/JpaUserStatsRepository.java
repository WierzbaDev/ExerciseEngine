package com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.analytics.domain.UserStats;
import com.wierzbadev.exerciseengine.analytics.domain.UserStatsRepository;
import com.wierzbadev.exerciseengine.analytics.infrastructure.mapper.UserStatsMapper;
import com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository.SpringUserStatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaUserStatsRepository implements UserStatsRepository {

    private final SpringUserStatsRepository repository;
    private final UserStatsMapper mapper;

    @Override
    public void save(UserStats stats) {
        repository.save(mapper.toEntity(stats));
    }

    @Override
    public Optional<UserStats> findByKeycloakId(String keycloakId) {
        return repository.findByKeycloakId(keycloakId)
                .map(mapper::toDomain);
    }
}
