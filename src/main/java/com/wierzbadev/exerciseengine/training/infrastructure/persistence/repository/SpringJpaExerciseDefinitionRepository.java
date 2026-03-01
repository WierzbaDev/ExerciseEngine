package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseDefinitionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Set;

public interface SpringJpaExerciseDefinitionRepository extends JpaRepository<ExerciseDefinitionEntity, Long> {

    @Query("""
        SELECT e.id
        FROM ExerciseDefinitionEntity e
        WHERE e.id in :ids
    """)
    Set<Long> findExistingIds(@Param("ids") Set<Long> ids);
}
