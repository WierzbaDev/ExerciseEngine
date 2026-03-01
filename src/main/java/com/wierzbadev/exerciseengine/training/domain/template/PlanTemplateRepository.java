package com.wierzbadev.exerciseengine.training.domain.template;

import java.util.List;

public interface PlanTemplateRepository {
    void save(PlanTemplate template);
    List<PlanTemplate> findAll();
}
