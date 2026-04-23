package com.wierzbadev.exerciseengine.billing.infrastructure.rest;

import com.wierzbadev.exerciseengine.billing.application.payment.RestoreApplePurchasesUseCase;
import jakarta.validation.Valid;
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
@RequestMapping("/api/v1/billing/restore")
public class RestorePaymentController {

    private final RestoreApplePurchasesUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> restoreProducts(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody @Valid RestorePaymentRequest request) {

        String keycloakId = jwt.getSubject();
        useCase.execute(keycloakId, request.receipt());
        return ResponseEntity.ok().build();
    }
}

