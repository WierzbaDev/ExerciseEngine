package com.wierzbadev.exerciseengine.terms.application;

import com.wierzbadev.exerciseengine.terms.domain.Terms;
import com.wierzbadev.exerciseengine.terms.domain.TermsAcceptanceRepository;
import com.wierzbadev.exerciseengine.terms.domain.TermsRepository;
import com.wierzbadev.exerciseengine.terms.domain.exception.TermsNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TermsPolicyImpl implements TermsPolicy{

    private final TermsRepository repository;
    private final TermsAcceptanceRepository acceptanceRepository;

    @Override
    @Transactional(readOnly = true)
    public boolean hasAccepted(String keycloakId) {

        Terms terms = repository.findLatest()
                .orElseThrow(() -> new TermsNotFoundException("Terms not found"));

        return acceptanceRepository.existsByKeycloakIdAndTermsId(keycloakId, terms.getId());
    }
}
