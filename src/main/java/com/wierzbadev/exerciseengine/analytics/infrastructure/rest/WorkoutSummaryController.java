package com.wierzbadev.exerciseengine.analytics.infrastructure.rest;

import com.wierzbadev.exerciseengine.analytics.application.WorkoutSummaryUseCase;
import com.wierzbadev.exerciseengine.analytics.application.response.WorkoutSummaryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/workout/summary")
public class WorkoutSummaryController {

    private final WorkoutSummaryUseCase useCase;

    @GetMapping
    public ResponseEntity<WorkoutSummaryResponse> summary(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(subject));
    }
}
