package com.wierzbadev.exerciseengine.training.domain.template;

public interface ExerciseDefinitionRepository {
    void save(ExerciseDefinition definition);
    boolean existsById(Long id);
}
