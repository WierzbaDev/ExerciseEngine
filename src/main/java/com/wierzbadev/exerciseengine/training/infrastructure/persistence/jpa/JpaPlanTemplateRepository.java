package com.wierzbadev.exerciseengine.training.infrastructure.persistence.jpa;

import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplate;
import com.wierzbadev.exerciseengine.training.domain.template.PlanTemplateRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository.SpringBootPlanTemplateRepository;
import com.wierzbadev.exerciseengine.training.infrastructure.mapper.PlanTemplateMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class JpaPlanTemplateRepository implements PlanTemplateRepository {

    private final SpringBootPlanTemplateRepository repository;
    private final PlanTemplateMapper mapper;

    @Override
    public PlanTemplate save(PlanTemplate template) {
        var entity = repository.save(mapper.toEntity(template));
        return mapper.toDomain(entity);
    }

    @Override
    public List<PlanTemplate> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
