package com.wierzbadev.exerciseengine.terms.infrastructure.rest;

import com.wierzbadev.exerciseengine.terms.application.ConfirmLatestTermsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/terms/confirm")
public class ConfirmLatestTermsController {

    private final ConfirmLatestTermsUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> execute(@AuthenticationPrincipal Jwt jwt) {
        String keycloakId = jwt.getSubject();
        useCase.execute(keycloakId);

        return ResponseEntity.noContent().build();
    }
}
