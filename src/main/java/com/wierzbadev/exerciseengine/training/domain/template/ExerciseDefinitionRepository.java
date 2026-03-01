package com.wierzbadev.exerciseengine.training.domain.template;

import java.util.Set;

public interface ExerciseDefinitionRepository {
    ExerciseDefinition save(ExerciseDefinition definition);
    boolean existsById(Long id);

    Set<Long> findExistingIds(Set<Long> ids);
}
