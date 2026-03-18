package com.wierzbadev.exerciseengine.training.infrastructure.controller.schedule;

import com.wierzbadev.exerciseengine.training.application.schedule.GetUserWorkoutScheduleUseCase;
import com.wierzbadev.exerciseengine.training.application.schedule.response.WorkoutScheduleDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/workout/schedule")
public class GetUserWorkoutScheduleController {

    private final GetUserWorkoutScheduleUseCase useCase;

    @GetMapping
    public ResponseEntity<WorkoutScheduleDto> getUserWorkoutSchedule(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        return ResponseEntity.ok(useCase.getUserWorkoutSchedule(subject));
    }
}
