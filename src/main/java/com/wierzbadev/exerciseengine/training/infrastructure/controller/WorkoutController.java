package com.wierzbadev.exerciseengine.training.infrastructure.controller;

import com.wierzbadev.exerciseengine.training.application.workout.EvaluateWorkoutUseCase;
import com.wierzbadev.exerciseengine.training.application.workout.WorkoutRequest;
import com.wierzbadev.exerciseengine.training.application.workout.response.DecisionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/workout")
public class WorkoutController {

    private final EvaluateWorkoutUseCase useCase;

    @PostMapping("/evaluate")
    public ResponseEntity<DecisionResponse> evaluate(@AuthenticationPrincipal Jwt jwt, @RequestBody WorkoutRequest request) {
        String keycloakId = jwt.getSubject();
        DecisionResponse decision = useCase.execute(
                keycloakId,
                request.exerciseId(),
                request.setInputs()
        );

        return ResponseEntity.ok(decision);
    }
}
