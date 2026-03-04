package com.wierzbadev.exerciseengine.terms.application;

import com.wierzbadev.exerciseengine.terms.domain.Terms;
import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptance;
import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptanceRepository;
import com.wierzbadev.exerciseengine.terms.domain.TermsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfirmLatestTermsUseCase {

    private final TermsRepository repository;
    private final TermsAcceptanceRepository acceptanceRepository;

    @Transactional
    public void execute(String keycloakId) {
        Terms terms = repository.findLatest()
                .orElseThrow(() -> new IllegalArgumentException("Terms not found"));

        boolean alreadyConfirmed = acceptanceRepository.existsByKeycloakIdAndTermsId(
                keycloakId, terms.getId()
        );

        if (alreadyConfirmed) {
            return;
        }

        TermsAcceptance acceptance = TermsAcceptance.accept(keycloakId, terms.getId());

        acceptanceRepository.save(acceptance);
    }
}
