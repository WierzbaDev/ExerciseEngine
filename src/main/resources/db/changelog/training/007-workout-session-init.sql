--liquibase formatted sql

--changeset WierzbaDev:training-007

CREATE TABLE workout_sessions (
    id BIGSERIAL PRIMARY KEY,

    keycloak_id VARCHAR(255),
    day_index INT,

    status VARCHAR(50),

    start_time TIMESTAMP,
    end_time TIMESTAMP,

    training_plan_id BIGINT,

    CONSTRAINT fk_workout_session_plan
      FOREIGN KEY (training_plan_id)
          REFERENCES training_plans(id)
          ON DELETE SET NULL
);