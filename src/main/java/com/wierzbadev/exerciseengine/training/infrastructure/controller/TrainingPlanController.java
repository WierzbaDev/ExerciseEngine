package com.wierzbadev.exerciseengine.training.infrastructure.controller;

import com.wierzbadev.exerciseengine.training.application.trainingplan.view.TrainingPlanView;
import com.wierzbadev.exerciseengine.training.application.workout.GetTrainingPlanUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/plans")
public class TrainingPlanController {

    private final GetTrainingPlanUseCase useCase;

    @GetMapping
    public ResponseEntity<TrainingPlanView> getTrainingPlan(@AuthenticationPrincipal Jwt jwt) {
        String keycloakId = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(keycloakId));
    }
}
