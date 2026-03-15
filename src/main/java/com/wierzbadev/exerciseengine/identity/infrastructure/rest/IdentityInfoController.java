package com.wierzbadev.exerciseengine.identity.infrastructure.rest;

import com.wierzbadev.exerciseengine.identity.application.GetCurrentUserUseCase;
import com.wierzbadev.exerciseengine.identity.application.MeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/info")
public class IdentityInfoController {

    private final GetCurrentUserUseCase useCase;

    @GetMapping("/me")
    public ResponseEntity<MeResponse> getMe(@AuthenticationPrincipal Jwt jwt) {
        String subject = jwt.getSubject();
        return ResponseEntity.ok(useCase.execute(subject));
    }
}
