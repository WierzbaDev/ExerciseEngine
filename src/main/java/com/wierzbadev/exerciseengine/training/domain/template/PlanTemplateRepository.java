package com.wierzbadev.exerciseengine.training.domain.template;

import java.util.List;

public interface PlanTemplateRepository {
    PlanTemplate save(PlanTemplate template);
    List<PlanTemplate> findAll();
}
