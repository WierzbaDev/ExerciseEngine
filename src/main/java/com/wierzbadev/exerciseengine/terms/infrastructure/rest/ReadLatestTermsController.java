package com.wierzbadev.exerciseengine.terms.infrastructure.rest;

import com.wierzbadev.exerciseengine.terms.application.ReadLatestTermsUseCase;
import com.wierzbadev.exerciseengine.terms.application.TermsDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/terms/latest")
public class ReadLatestTermsController {

    private final ReadLatestTermsUseCase useCase;

    @GetMapping
    public ResponseEntity<TermsDto> readLatestTerms() {
        return ResponseEntity.ok(useCase.readLatest());
    }
}
