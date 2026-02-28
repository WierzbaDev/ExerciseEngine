package com.wierzbadev.exerciseengine.training.application.exercisedefinition;

import com.wierzbadev.exerciseengine.training.domain.shared.valueobject.ExerciseName;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinition;
import com.wierzbadev.exerciseengine.training.domain.template.ExerciseDefinitionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CreateExerciseDefinitionUseCase {

    private final ExerciseDefinitionRepository repository;

    @Transactional(isolation = Isolation.READ_COMMITTED, propagation = Propagation.REQUIRED)
    public void execute(CreateExerciseDefinitionCommand command) {

        log.info("Creating exercise definition: name = {}, type = {}", command.name(), command.type());

        ExerciseDefinition definition = ExerciseDefinition.create(
                null,
                new ExerciseName(command.name()),
                command.primaryGroup(),
                command.secondaryGroup(),
                command.type()
        );

        repository.save(definition);

        log.info("Exercise definition created name = {}", command.name());
    }
}
