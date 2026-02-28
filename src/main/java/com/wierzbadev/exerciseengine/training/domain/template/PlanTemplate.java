package com.wierzbadev.exerciseengine.training.domain.template;

import com.wierzbadev.exerciseengine.training.domain.template.valueobject.PlanTemplateName;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class PlanTemplate {
    private final Long id;
    private final PlanTemplateName name;
    private final TrainingGoal goal;
    private int sessionsPerWeek;

    private List<TemplateExercise> exercises;

    public void addExercise(TemplateExercise exercise) {
        exercises.add(exercise);
    }

    public List<TemplateExercise> getExercises() {
        return List.copyOf(exercises);
    }
}
