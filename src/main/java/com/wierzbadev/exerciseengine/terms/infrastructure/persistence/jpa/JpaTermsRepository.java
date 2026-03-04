package com.wierzbadev.exerciseengine.terms.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.terms.domain.Terms;
import com.wierzbadev.exerciseengine.terms.domain.TermsRepository;
import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import com.wierzbadev.exerciseengine.terms.infrastructure.mapper.TermsMapper;
import com.wierzbadev.exerciseengine.terms.infrastructure.persistence.repository.SpringTermsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaTermsRepository implements TermsRepository {

    private final SpringTermsRepository repository;
    private final TermsMapper mapper;

    @Override
    public boolean existsByVersion(int version) {
        return repository.existsByVersion(version);
    }

    @Override
    public Optional<Terms> findLatest() {
        return repository.findTopByOrderByVersionDesc()
                .map(mapper::toDomain);
    }

    @Override
    public void save(Terms terms) {
        repository.save(mapper.toEntity(terms));
    }

    @Override
    public Optional<Terms> findByTermsId(TermsId termsId) {
        return repository.findById(termsId.value())
                .map(mapper::toDomain);
    }
}
