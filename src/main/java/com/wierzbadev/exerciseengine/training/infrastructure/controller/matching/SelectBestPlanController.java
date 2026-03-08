package com.wierzbadev.exerciseengine.training.infrastructure.controller.matching;

import com.wierzbadev.exerciseengine.training.application.matching.SelectBestPlanUseCase;
import com.wierzbadev.exerciseengine.training.application.matching.SelectedPlanView;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/training-plans/select")
public class SelectBestPlanController {

    private final SelectBestPlanUseCase useCase;

    @PostMapping
    public ResponseEntity<SelectedPlanView> selectBestPlan(@AuthenticationPrincipal Jwt jwt) {

        String keycloakId = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(keycloakId));
    }
}
