package com.wierzbadev.exerciseengine.training.infrastructure.controller;

import com.wierzbadev.exerciseengine.training.application.exercisedefinition.CreateExerciseDefinitionCommand;
import com.wierzbadev.exerciseengine.training.application.exercisedefinition.CreateExerciseDefinitionUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/exercise-definitions")
public class ExerciseDefinitionController {

    private final CreateExerciseDefinitionUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> createExerciseDefinition(@RequestBody CreateExerciseDefinitionCommand command) {
        useCase.execute(command);
        return ResponseEntity.ok().build();
    }
}
