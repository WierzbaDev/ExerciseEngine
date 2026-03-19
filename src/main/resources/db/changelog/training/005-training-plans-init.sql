--liquibase formatted sql

--changeset WierzbaDev:training-005

CREATE TABLE training_plans (
    id BIGSERIAL PRIMARY KEY,
    keycloak_id VARCHAR(255),

    sessions_per_week INT,
    current_week INT,
    block_length INT,
    workouts_completed_in_week INT,

    active BOOLEAN,

    plan_template_id BIGINT NOT NULL,

    CONSTRAINT fk_training_plan_template
        FOREIGN KEY (plan_template_id)
            REFERENCES plan_templates(id)
);

CREATE UNIQUE INDEX unique_active_plan_per_user
    ON training_plans(keycloak_id)
    WHERE active = true;