package com.wierzbadev.exerciseengine.training.infrastructure.controller.userprofile;

import com.wierzbadev.exerciseengine.training.application.profile.DefaultProfileUseCase;
import com.wierzbadev.exerciseengine.training.application.profile.command.CreateDefaultCommand;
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
@RequestMapping("/api/v1/profile/default")
public class DefaultProfileController {

    private final DefaultProfileUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> createDefaultProfile(@AuthenticationPrincipal Jwt jwt,
                                                 @RequestBody CreateDefaultCommand cmd) {
        String subject = jwt.getSubject();
        useCase.execute(subject, cmd);

        return ResponseEntity.ok().build();
    }
}
