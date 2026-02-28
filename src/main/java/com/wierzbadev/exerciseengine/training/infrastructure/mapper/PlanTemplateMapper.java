package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.TemplateExercise;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.PlanTemplateName;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.PlanTemplateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TemplateExerciseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PlanTemplateMapper {

    private final TemplateExerciseMapper mapper;

    public PlanTemplate toDomain(PlanTemplateEntity e) {

        List<TemplateExercise> exercises = e.getExercises().stream()
                .map(mapper::toDomain)
                .toList();

        return new PlanTemplate(
                e.getId(),
                new PlanTemplateName(e.getName()),
                e.getGoal(),
                e.getSessionsPerWeek(),
                exercises
        );
    }

    public PlanTemplateEntity toEntity(PlanTemplate d) {
        PlanTemplateEntity entity = new PlanTemplateEntity();

        List<TemplateExerciseEntity> exercises = d.getExercises().stream()
                        .map(exercise -> mapper.toEntity(exercise, entity))
                        .toList();

        entity.setId(d.getId());
        entity.setName(d.getName().value());
        entity.setGoal(d.getGoal());
        entity.setSessionsPerWeek(d.getSessionsPerWeek());
        entity.setExercises(exercises);

        return entity;
    }
}
