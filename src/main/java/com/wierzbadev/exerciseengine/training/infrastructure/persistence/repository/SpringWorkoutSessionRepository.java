package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.domain.session.WorkoutStatus;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.WorkoutSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Optional;

public interface SpringWorkoutSessionRepository extends JpaRepository<WorkoutSessionEntity, Long> {
    Optional<WorkoutSessionEntity> findByKeycloakIdAndStatus(String keycloakId, WorkoutStatus status);

    @Query("""
        select count(ws)
        from WorkoutSessionEntity ws
        where ws.keycloakId = :keycloakId
        and ws.status = com.wierzbadev.exerciseengine.training.domain.session.WorkoutStatus.COMPLETED
        and ws.startTime >= :start
        and ws.startTime < :end
    """)
    long countCompletedThisWeek(
            String keycloakId,
            LocalDateTime start,
            LocalDateTime end
    );

    @Query("""
    select tp.sessionsPerWeek
    from TrainingPlanEntity tp
    where tp.keycloakId = :keycloakId
    and tp.active = true
""")
    Optional<Integer> findTargetSessionsPerWeek(String keycloakId);

    void deleteByKeycloakId(String keycloakId);
}
