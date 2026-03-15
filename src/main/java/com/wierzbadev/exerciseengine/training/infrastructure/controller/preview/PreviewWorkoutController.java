package com.wierzbadev.exerciseengine.training.infrastructure.controller.preview;

import com.wierzbadev.exerciseengine.training.application.preview.TrainingPlanPreviewResponse;
import com.wierzbadev.exerciseengine.training.application.preview.TrainingPlanPreviewUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/plan/preview")
public class PreviewWorkoutController {

    private final TrainingPlanPreviewUseCase useCase;

    @GetMapping
    public ResponseEntity<TrainingPlanPreviewResponse> preview(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(subject));
    }
}
