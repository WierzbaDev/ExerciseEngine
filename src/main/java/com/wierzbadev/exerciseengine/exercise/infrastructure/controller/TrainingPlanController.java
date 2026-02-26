package com.wierzbadev.exerciseengine.exercise.infrastructure.controller;

import com.wierzbadev.exerciseengine.exercise.application.GetTrainingPlanUseCase;
import com.wierzbadev.exerciseengine.exercise.application.TrainingPlanView;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/plans")
public class TrainingPlanController {

    private final GetTrainingPlanUseCase useCase;

    @GetMapping("/{userId}") // FIXME IDOR
    public ResponseEntity<TrainingPlanView> getTrainingPlan(@PathVariable Long userId) {
        return ResponseEntity.ok(useCase.execute(userId));
    }
}
