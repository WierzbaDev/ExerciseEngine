package com.wierzbadev.exerciseengine.training.domain.template;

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

    private ExerciseType type;
}
