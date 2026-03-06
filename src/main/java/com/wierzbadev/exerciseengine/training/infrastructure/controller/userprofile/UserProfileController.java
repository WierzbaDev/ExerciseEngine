package com.wierzbadev.exerciseengine.training.infrastructure.controller.userprofile;

import com.wierzbadev.exerciseengine.training.application.profile.CreateProfileUseCase;
import com.wierzbadev.exerciseengine.training.application.profile.command.CreateProfileCommand;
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
@RequestMapping("/api/v1/workout/profile")
public class UserProfileController {

    private final CreateProfileUseCase createProfileUseCase;

    @PostMapping
    public ResponseEntity<Void> createProfile(@AuthenticationPrincipal Jwt jwt,
                                              @RequestBody @Valid CreateProfileRequest request) {
        String keycloakId = jwt.getSubject();
        CreateProfileCommand command = new CreateProfileCommand(
                request.goal(),
                request.level(),
                request.fatigueTolerance(),
                request.daysPerWeek(),
                request.availableEquipments(),
                request.sessionDuration()
        );

        createProfileUseCase.execute(keycloakId, command);
        return ResponseEntity.noContent().build();
    }
}
