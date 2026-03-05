package com.wierzbadev.exerciseengine.training.infrastructure.controller.matching;

import com.wierzbadev.exerciseengine.training.application.matching.SelectBestPlanCommand;
import com.wierzbadev.exerciseengine.training.application.matching.SelectBestPlanUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/training-plans/select")
public class SelectBestPlanController {

    private final SelectBestPlanUseCase useCase;

    @PostMapping
    public ResponseEntity<Long> selectBestPlan(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody @Valid SelectBestPlanRequest request) {

        String keycloakId = jwt.getSubject();

        SelectBestPlanCommand command = new SelectBestPlanCommand(
                request.goal(),
                request.level(),
                request.fatigue(),
                request.minMinutes(),
                request.maxMinutes(),
                request.daysPerWeek(),
                request.availableEquipment()
        );

        return ResponseEntity.ok(useCase.execute(keycloakId, command));
    }
}
