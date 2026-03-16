package com.wierzbadev.exerciseengine.training.infrastructure.controller.currentworkout;

import com.wierzbadev.exerciseengine.training.application.workout.GetCurrentWorkoutUseCase;
import com.wierzbadev.exerciseengine.training.application.workout.response.CurrentWorkoutResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/workout/current")
public class GetCurrentWorkoutController {

    private final GetCurrentWorkoutUseCase useCase;

    @GetMapping
    public ResponseEntity<CurrentWorkoutResponse> nextWorkout(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(subject));
    }
}
