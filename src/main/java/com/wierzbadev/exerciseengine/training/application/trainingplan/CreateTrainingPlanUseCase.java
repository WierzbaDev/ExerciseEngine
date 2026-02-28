package com.wierzbadev.exerciseengine.training.application.trainingplan;

import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.ProgressionFactory;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplateRepository;
import com.wierzbadev.exerciseengine.training.domain.template.TemplateExercise;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.PlanTemplateName;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.TrainingGoal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CreateTrainingPlanUseCase {
    private final PlanTemplateRepository repository;

    @Transactional
    public Long execute(CreateTrainingPlanCommand command) {

        TrainingGoal goal = command.goal() == null
                ? TrainingGoal.BASIC
                : TrainingGoal.valueOf(command.goal());

        PlanTemplate template = new PlanTemplate(
                null,
                new PlanTemplateName(command.name()),
                goal,
                command.dayPerWeek(),
                new ArrayList<>()
        );

        command.exercises().forEach(e -> {

            Progression progression = ProgressionFactory.create(e.progressionType());

            TemplateExercise exercise = new TemplateExercise(
                    e.exerciseDefinitionId(),
                    new Reps(e.repMin()),
                    new Reps(e.repMax()),
                    progression,
                    new Weight(e.increment())
            );

            template.addExercise(exercise);
        });

        repository.save(template);

        return template.getId();
    }
}
