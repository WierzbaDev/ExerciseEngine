package com.wierzbadev.exerciseengine.training.infrastructure.controller.currentworkout;

import com.wierzbadev.exerciseengine.training.application.workout.ExerciseView;
import com.wierzbadev.exerciseengine.training.application.workout.GetCurrentWorkoutUseCase;
import com.wierzbadev.exerciseengine.training.domain.plan.Exercise;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/workout/current")
public class GetCurrentWorkoutController {

    private final GetCurrentWorkoutUseCase useCase;

    @GetMapping
    public ResponseEntity<List<ExerciseView>> nextWorkout(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(subject));
    }
}
