--liquibase formatted sql

--changeset WierzbaDev:training-001

CREATE TABLE exercise_definitions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    primary_group VARCHAR(50),
    type VARCHAR(50)
);

CREATE TABLE exercise_secondary_groups (
    exercise_id BIGINT NOT NULL,
    muscle_group VARCHAR(50) NOT NULL,
    CONSTRAINT fk_exercise_secondary_groups
       FOREIGN KEY (exercise_id)
           REFERENCES exercise_definitions(id)
           ON DELETE CASCADE,
    CONSTRAINT unique_exercise_group
       UNIQUE (exercise_id, muscle_group)
);