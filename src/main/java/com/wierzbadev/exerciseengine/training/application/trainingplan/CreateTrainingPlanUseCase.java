package com.wierzbadev.exerciseengine.training.application.trainingplan;

import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionException;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.ProgressionFactory;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinitionRepository;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplateRepository;
import com.wierzbadev.exerciseengine.training.domain.template.TemplateExercise;
import com.wierzbadev.exerciseengine.training.domain.template.valueobject.PlanTemplateName;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CreateTrainingPlanUseCase {
    private final PlanTemplateRepository repository;
    private final ExerciseDefinitionRepository exerciseDefinitionRepository;

    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
    public Long execute(CreateTrainingPlanCommand command) {

        PlanTemplate template = new PlanTemplate(
                null,
                new PlanTemplateName(command.name()),
                command.goal(),
                command.dayPerWeek(),
                new ArrayList<>()
        );

        command.exercises().forEach(e -> {

            boolean exists = exerciseDefinitionRepository.existsById(e.exerciseDefinitionId());

            if (!exists) {
                throw new ExerciseDefinitionException(ExerciseDefinitionError.NOT_FOUND);
            }

            Progression progression = ProgressionFactory.create(e.progressionType());

            TemplateExercise exercise = new TemplateExercise(
                    null,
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
