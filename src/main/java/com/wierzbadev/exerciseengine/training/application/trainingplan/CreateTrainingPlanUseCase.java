package com.wierzbadev.exerciseengine.training.application.trainingplan;

import com.wierzbadev.exerciseengine.training.application.trainingplan.command.CreateTemplateExerciseCommand;
import com.wierzbadev.exerciseengine.training.application.trainingplan.command.CreateTrainingPlanCommand;
import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionError;
import com.wierzbadev.exerciseengine.training.domain.exceptions.definition.ExerciseDefinitionException;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.Progression;
import com.wierzbadev.exerciseengine.training.domain.progression.progression.ProgressionFactory;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Reps;
import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.Weight;
import com.wierzbadev.exerciseengine.training.domain.template.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateTrainingPlanUseCase {

    private final PlanTemplateRepository repository;
    private final ExerciseDefinitionRepository exerciseDefinitionRepository;

    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
    public Long execute(CreateTrainingPlanCommand command) {

        PlanTemplate template = PlanTemplate.create(
                command.name(),
                command.goal(),
                command.level(),
                command.profile(),
                command.splitType(),
                command.sessionPerWeek(),
                command.minMinutes(),
                command.maxMinutes(),
                command.cycleLengthWeeks()
        );

        Set<Long> ids = command.days().stream()
                .flatMap(d -> d.exercises().stream())
                .map(CreateTemplateExerciseCommand::exerciseDefinitionId)
                .collect(Collectors.toSet());

        Set<Long> existing = exerciseDefinitionRepository.findExistingIds(ids);

        if (existing.size() != ids.size()) {
            throw new ExerciseDefinitionException(ExerciseDefinitionError.NOT_FOUND);
        }

        command.days().forEach(dayCmd -> {

            TemplateWorkoutDay day = TemplateWorkoutDay.create(
                    dayCmd.dayIndex(),
                    dayCmd.name()
            );
            System.out.println("creating day: " + day.getDayIndex());


            dayCmd.exercises().forEach(e -> {

                Progression progression = ProgressionFactory.create(e.progressionType());

                TemplateExercise exercise = new TemplateExercise(
                        null,
                        e.exerciseDefinitionId(),
                        new Reps(e.repMin()),
                        new Reps(e.repMax()),
                        e.sets(),
                        progression,
                        new Weight(e.increment())
                );

                day.addExercise(exercise);
            });

            template.addTrainingDay(day);
        });


        if (command.requiredEquipments() != null) {
            command.requiredEquipments()
                    .forEach(template::addRequiredEquipment);
        }

        repository.save(template);

        log.info("Created training plan for {}", command.name());

        return template.getId();
    }
}