package com.wierzbadev.exerciseengine.analytics.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.analytics.application.ExerciseProgressionDto;
import com.wierzbadev.exerciseengine.analytics.infrastructure.entity.ExerciseStatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface SpringExerciseStatRepository extends JpaRepository<ExerciseStatEntity, Long> {

    @Query("""
        SELECT new com.wierzbadev.exerciseengine.analytics.application.ExerciseProgressionDto(
            e.exerciseDefinitionId,
            e.date,
            MAX(e.weight)
            )
            FROM ExerciseStatEntity e
            WHERE e.keycloakId = :keycloakId
            AND e.exerciseDefinitionId = :exerciseId
            AND e.date >= :from
            GROUP BY e.date, e.exerciseDefinitionId
            ORDER BY e.date
    """)
    List<ExerciseProgressionDto> findProgress(String keycloakId, Long exerciseId, LocalDate from);

    void deleteByKeycloakId(String keycloakId);
}
