package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseDefinitionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringJpaExerciseDefinitionRepository extends JpaRepository<ExerciseDefinitionEntity, Long> {
}
