package com.wierzbadev.exerciseengine.training.infrastructure.controller.todayworkout;

import com.wierzbadev.exerciseengine.training.application.todayworkout.TodayWorkoutResponse;
import com.wierzbadev.exerciseengine.training.application.todayworkout.TodayWorkoutUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/workout/today")
public class TodayWorkoutController {

    private final TodayWorkoutUseCase useCase;

    @GetMapping
    public ResponseEntity<TodayWorkoutResponse> todayWorkout(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(subject));
    }
}
