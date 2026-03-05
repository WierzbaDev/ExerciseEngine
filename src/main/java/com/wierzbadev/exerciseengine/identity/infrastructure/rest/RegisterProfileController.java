package com.wierzbadev.exerciseengine.identity.infrastructure.rest;

import com.wierzbadev.exerciseengine.identity.application.RegisterProfileUseCase;
import com.wierzbadev.exerciseengine.identity.application.command.CompleteProfileCommand;
import com.wierzbadev.exerciseengine.identity.infrastructure.rest.request.CompleteProfileRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user/complete-profile")
public class RegisterProfileController {

    private final RegisterProfileUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> completeProfile(@RequestBody @Valid CompleteProfileRequest request) {

        CompleteProfileCommand command = new CompleteProfileCommand(
                request.username(),
                request.dateOfBirth()
        );

        useCase.execute(command);
        return ResponseEntity.ok().build();
    }
}
