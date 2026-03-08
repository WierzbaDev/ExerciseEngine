package com.wierzbadev.exerciseengine.training.infrastructure.mapper;

import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.TemplateExercise;
import com.wierzbadev.exerciseengine.training.domain.template.TemplateWorkoutDay;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.CycleLengthWeeks;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.PlanTemplateName;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionDurationRange;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.SessionPerWeek;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.PlanTemplateEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.SessionDurationRangeEmbeddable;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TemplateExerciseEntity;
import com.wierzbadev.exerciseengine.training.infrastructure.entity.TemplateWorkoutDayEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class PlanTemplateMapper {

    private final TemplateWorkoutDayMapper mapper;

    public PlanTemplate toDomain(PlanTemplateEntity e) {

        List<TemplateWorkoutDay> workoutDays = e.getWorkoutDays().stream()
                .map(mapper::toDomain)
                .toList();


        return new PlanTemplate(
                e.getId(),
                new PlanTemplateName(e.getName()),
                e.getGoal(),
                e.getLevel(),
                e.getFatigue(),
                e.getSplitType(),
                new SessionPerWeek(e.getSessionsPerWeek()),
                new SessionDurationRange(
                        e.getSessionDuration().getMinMinutes(),
                        e.getSessionDuration().getMaxMinutes()
                ),
                new CycleLengthWeeks(e.getCycleLengthWeeks()),
                e.getRequiredEquipments(),
                workoutDays
        );
    }

    public PlanTemplateEntity toEntity(PlanTemplate d) {
        PlanTemplateEntity entity = new PlanTemplateEntity();

        List<TemplateWorkoutDayEntity> dayEntities = d.getWorkoutDays().stream()
                .map(mapper::toEntity)
                .collect(Collectors.toCollection(ArrayList::new));

        entity.setName(d.getName().value());
        entity.setGoal(d.getGoal());
        entity.setLevel(d.getLevel());
        entity.setFatigue(d.getFatigue());
        entity.setSplitType(d.getSplitType());
        entity.setSessionsPerWeek(d.getSessionPerWeek().value());
        entity.setSessionDuration(new SessionDurationRangeEmbeddable(
                d.getSessionDuration().minMinutes(),
                d.getSessionDuration().maxMinutes()
        ));
        entity.setCycleLengthWeeks(d.getCycleLengthWeeks().value());

        entity.setRequiredEquipments(
                new HashSet<>(d.getRequiredEquipments())
        );

        dayEntities.forEach(day -> day.setPlanTemplate(entity));

        entity.setWorkoutDays(dayEntities);

        return entity;
    }
}
