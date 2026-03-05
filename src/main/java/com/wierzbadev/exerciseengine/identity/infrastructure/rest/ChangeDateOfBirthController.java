package com.wierzbadev.exerciseengine.identity.infrastructure.rest;

import com.wierzbadev.exerciseengine.identity.application.ChangeDateOfBirthUseCase;
import com.wierzbadev.exerciseengine.identity.application.command.ChangeDateOfBirthCommand;
import com.wierzbadev.exerciseengine.identity.infrastructure.rest.request.ChangeDateOfBirthRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user/edit")
public class ChangeDateOfBirthController {

    private final ChangeDateOfBirthUseCase useCase;

    @PatchMapping
    public ResponseEntity<Void> changeDateOfBirth(@RequestBody @Valid ChangeDateOfBirthRequest request) {
        ChangeDateOfBirthCommand command = new ChangeDateOfBirthCommand(
                request.dateOfBirth()
        );

        useCase.execute(command);
        return ResponseEntity.noContent().build();
    }
}
