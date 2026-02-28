package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinition;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseDefinitionEntity;
import org.springframework.stereotype.Component;

@Component
public class ExerciseDefinitionMapper {

    public ExerciseDefinition toDomain(ExerciseDefinitionEntity e) {
        return new ExerciseDefinition(
                e.getId(),
                new ExerciseName(e.getName()),
                e.getPrimaryGroup(),
                e.getSecondaryGroups(),
                e.getType()
        );
    }

    public ExerciseDefinitionEntity toEntity(ExerciseDefinition d) {
        ExerciseDefinitionEntity entity = new ExerciseDefinitionEntity();

        entity.setId(d.getId());
        entity.setType(d.getType());
        entity.setName(d.getName().name());
        entity.setPrimaryGroup(d.getPrimaryGroup());
        entity.setSecondaryGroups(d.getSecondaryGroups());

        return entity;
    }
}
