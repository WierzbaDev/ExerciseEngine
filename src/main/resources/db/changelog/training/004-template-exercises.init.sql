--liquibase formatted sql

--changeset WierzbaDev:training-004

CREATE TABLE template_exercises (
    id BIGSERIAL PRIMARY KEY,

    exercise_definition_id BIGINT NOT NULL,
    workout_day_id BIGINT,

    rep_range_min INT,
    rep_range_max INT,
    progression_type VARCHAR(50),

    sets INT,
    increment DOUBLE PRECISION,

    CONSTRAINT fk_template_exercise_definition
        FOREIGN KEY (exercise_definition_id)
            REFERENCES exercise_definitions(id),

    CONSTRAINT fk_template_exercise_day
        FOREIGN KEY (workout_day_id)
            REFERENCES template_workout_days(id)
            ON DELETE CASCADE
);