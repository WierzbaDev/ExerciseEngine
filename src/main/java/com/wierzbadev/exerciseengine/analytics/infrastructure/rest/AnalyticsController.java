package com.wierzbadev.exerciseengine.analytics.infrastructure.rest;

import com.wierzbadev.exerciseengine.analytics.application.AnalyticsQueryService;
import com.wierzbadev.exerciseengine.analytics.application.ExerciseProgressionDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/analytics")
public class AnalyticsController {

    private final AnalyticsQueryService service;

    @GetMapping("/exercise-progression")
    public ResponseEntity<List<ExerciseProgressionDto>> progress(
            @RequestParam Long exerciseId,
            @RequestParam int days,
            @AuthenticationPrincipal Jwt jwt
            ) {
        String keycloakId = jwt.getSubject();
        return ResponseEntity.ok(service.getExerciseProgress(keycloakId, exerciseId, days));
    }
}
