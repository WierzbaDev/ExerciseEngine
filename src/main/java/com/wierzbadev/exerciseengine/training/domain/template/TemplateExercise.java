package com.wierzbadev.exerciseengine.training.domain.template;

import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TemplateExercise {

    private final Long id;
    private final Long exerciseDefinitionId;

    private Reps repRangeMin;
    private Reps repRangeMax;

    private int sets;

    private Progression progression;

    private Weight increment;
}
