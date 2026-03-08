package com.wierzbadev.exerciseengine.terms.application;

import com.wierzbadev.exerciseengine.terms.domain.TermsRepository;
import com.wierzbadev.exerciseengine.terms.domain.exception.TermsNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReadLatestTermsUseCase {
    private final TermsRepository repository;

    @Transactional(readOnly = true)
    public TermsDto readLatest() {
        return repository.findLatest()
                .map(t -> new TermsDto(
                        t.getId().value(),
                        t.getVersion(),
                        t.getContent()
                ))
                .orElseThrow(() -> new TermsNotFoundException("Not found latest terms"));
    }
}
