package com.wierzbadev.exerciseengine.training.domain.template;

import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionException;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ExerciseType;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.MuscleGroup;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Set;

@Getter
@AllArgsConstructor
public class ExerciseDefinition {

    private final Long id;
    private final ExerciseName name;

    private final MuscleGroup primaryGroup;
    private final Set<MuscleGroup> secondaryGroups;

    private final ExerciseType type;

    public static ExerciseDefinition create(Long id,
            ExerciseName name,
            MuscleGroup primaryGroup,
            Set<MuscleGroup> secondaryGroups,
            ExerciseType type
    ) {

        if (secondaryGroups != null && secondaryGroups.contains(primaryGroup)) {
            throw new ExerciseDefinitionException(ExerciseDefinitionError.PRIMARY_EQUALS_SECONDARY);
        }

        return new ExerciseDefinition(
                id,
                name,
                primaryGroup,
                secondaryGroups,
                type
        );
    }
}
