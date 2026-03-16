package com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.analytics.domain.UserStats;
import com.wierzbadev.exerciseengine.analytics.infrastructure.entity.UserStatsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringUserStatsRepository extends JpaRepository<UserStatsEntity, Long> {
    Optional<UserStats> findByKeycloakId(String keycloakId);
}
