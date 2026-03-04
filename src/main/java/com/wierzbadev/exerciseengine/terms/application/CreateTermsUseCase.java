package com.wierzbadev.exerciseengine.terms.application;

import com.wierzbadev.exerciseengine.terms.application.command.CreateTermsCommand;
import com.wierzbadev.exerciseengine.terms.domain.Terms;
import com.wierzbadev.exerciseengine.terms.domain.TermsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateTermsUseCase {

    private final TermsRepository repository;

    @Transactional
    public void execute(CreateTermsCommand command) {

        if (repository.existsByVersion(command.version())) {
            throw new IllegalArgumentException("Version already exists");
        }

        Terms terms = Terms.createNew(
                command.version(),
                command.content()
        );

        repository.save(terms);
    }
}
