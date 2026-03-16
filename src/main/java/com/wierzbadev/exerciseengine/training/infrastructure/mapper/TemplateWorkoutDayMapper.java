package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.template.TemplateWorkoutDay;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TemplateExerciseEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TemplateWorkoutDayEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class TemplateWorkoutDayMapper {

    private final TemplateExerciseMapper mapper;

    public TemplateWorkoutDay toDomain(TemplateWorkoutDayEntity e) {
        TemplateWorkoutDay domain = new TemplateWorkoutDay(e.getId(), e.getName(), e.getDayIndex());

        e.getExercises()
                .forEach(ex ->
                        domain.addExercise(mapper.toDomain(ex))
                );

        return domain;
    }

    public TemplateWorkoutDayEntity toEntity(TemplateWorkoutDay d) {
        TemplateWorkoutDayEntity entity = new TemplateWorkoutDayEntity();

        entity.setId(d.getId());
        entity.setDayIndex(d.getDayIndex());
        entity.setName(d.getName());

        System.out.println("save day index = " + d.getDayIndex());

        List<TemplateExerciseEntity> exercises = d.getExercises().stream()
                        .map(ex -> mapper.toEntity(ex, entity))
                                .toList();

        entity.setExercises(exercises);

        return entity;
    }
}
