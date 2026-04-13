--liquibase formatted sql

--changeset WierzbaDev:training-008

CREATE TABLE exercise_sessions (
    id BIGSERIAL PRIMARY KEY,

    exercise_state_id BIGINT,
    workout_session_id BIGINT,

    performed_at TIMESTAMP,

    CONSTRAINT fk_exercise_session_workout
       FOREIGN KEY (workout_session_id)
           REFERENCES workout_sessions(id)
           ON DELETE CASCADE
);