package com.wierzbadev.exerciseengine.training.infrastructure.persistence.repository;

import com.wierzbadev.exerciseengine.training.infrastructure.entity.PlanTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringBootPlanTemplateRepository extends JpaRepository<PlanTemplateEntity, Long> {
}
