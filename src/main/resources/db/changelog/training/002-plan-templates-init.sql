--liquibase formatted sql

--changeset WierzbaDev:training-002

CREATE TABLE plan_templates (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    goal VARCHAR(50),
    level VARCHAR(50),
    fatigue VARCHAR(50),
    split_type VARCHAR(50),
    sessions_per_week INT,
    cycle_length_weeks INT,

    -- embedded
    min_minutes INT NOT NULL,
    max_minutes INT NOT NULL
);

CREATE TABLE plan_template_equipments (
    plan_template_id BIGINT NOT NULL,
    equipment VARCHAR(50) NOT NULL,

    CONSTRAINT fk_plan_template_equipment
      FOREIGN KEY (plan_template_id)
          REFERENCES plan_templates(id)
          ON DELETE CASCADE,

    CONSTRAINT unique_plan_template_equipment
      UNIQUE (plan_template_id, equipment)
);