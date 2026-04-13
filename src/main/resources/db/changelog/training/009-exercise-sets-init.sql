--liquibase formatted sql

--changeset WierzbaDev:training-009

CREATE TABLE exercise_sets (
    id BIGSERIAL PRIMARY KEY,

    session_id BIGINT,

    weight DOUBLE PRECISION,
    reps INT,
    rpe DOUBLE PRECISION,
    failed BOOLEAN,

    failure_type VARCHAR(50),

    CONSTRAINT fk_exercise_set_session
       FOREIGN KEY (session_id)
           REFERENCES exercise_sessions(id)
           ON DELETE CASCADE
);