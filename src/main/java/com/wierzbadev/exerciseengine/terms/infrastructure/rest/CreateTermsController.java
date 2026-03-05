package com.wierzbadev.exerciseengine.terms.infrastructure.rest;

import com.wierzbadev.exerciseengine.terms.application.CreateTermsUseCase;
import com.wierzbadev.exerciseengine.terms.application.command.CreateTermsCommand;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/terms/create")
public class CreateTermsController {

    private final CreateTermsUseCase useCase;

    @PostMapping
    public ResponseEntity<Void> createTerms(@RequestBody @Valid CreateTermsRequest request) {

        CreateTermsCommand command = new CreateTermsCommand(
                request.version(),
                request.content()
        );

        useCase.execute(command);
        return ResponseEntity.noContent().build();
    }
}
