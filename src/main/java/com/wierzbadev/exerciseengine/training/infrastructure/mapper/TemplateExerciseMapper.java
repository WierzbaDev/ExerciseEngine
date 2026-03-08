package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.TemplateExercise;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.ProgressionType;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.ExerciseDefinitionEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.PlanTemplateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TemplateExerciseEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TemplateWorkoutDayEntity;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TemplateExerciseMapper {

    private final ProgressionMapper mapper;
    private final EntityManager entityManager;

    public TemplateExercise toDomain(TemplateExerciseEntity e) {

        Progression progression = mapper.toDomain(e.getProgressionType().name());

        return new TemplateExercise(
                e.getId(),
                e.getExerciseDefinition().getId(),
                new Reps(e.getRepRangeMin()),
                new Reps(e.getRepRangeMax()),
                e.getSets(),
                progression,
                new Weight(e.getIncrement())
        );
    }

    public TemplateExerciseEntity toEntity(TemplateExercise d, TemplateWorkoutDayEntity e) {
        TemplateExerciseEntity entity = new TemplateExerciseEntity();

        var progression = mapper.progressionToString(d.getProgression());
        ProgressionType type = progression == null
                ? ProgressionType.DOUBLE
                : ProgressionType.valueOf(progression);

        ExerciseDefinitionEntity definitionRef = entityManager.getReference(
                ExerciseDefinitionEntity.class,
                d.getExerciseDefinitionId()
        );

        entity.setId(d.getId());
        entity.setExerciseDefinition(definitionRef);
        entity.setRepRangeMin(d.getRepRangeMin().getReps());
        entity.setRepRangeMax(d.getRepRangeMax().getReps());
        entity.setWorkoutDay(e);
        entity.setSets(d.getSets());
        entity.setProgressionType(type);
        entity.setIncrement(d.getIncrement().getWeight());

        return entity;
    }
}
