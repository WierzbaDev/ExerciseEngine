package com.wierzbadev.exerciseengine.terms.infrastructure.mapper;

import com.wierzbadev.exerciseengine.terms.domain.Terms;
import com.wierzbadev.exerciseengine.terms.domain.valueobject.TermsId;
import com.wierzbadev.exerciseengine.terms.infrastructure.entity.TermsEntity;
import org.springframework.stereotype.Component;

@Component
public class TermsMapper {

    public Terms toDomain(TermsEntity e) {
        return Terms.restore(
                new TermsId(e.getId()),
                e.getVersion(),
                e.getContent(),
                e.getEffectiveFrom()
        );
    }

    public TermsEntity toEntity(Terms t) {
        TermsEntity entity = new TermsEntity();

        entity.setId(t.getId().value());
        entity.setVersion(t.getVersion());
        entity.setContent(t.getContent());
        entity.setEffectiveFrom(t.getEffectiveFrom());

        return entity;
    }
}
