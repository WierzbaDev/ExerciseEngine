--liquibase formatted sql

--changeset WierzbaDev:training-010

CREATE TABLE user_profiles (
    id BIGSERIAL PRIMARY KEY,
    keycloak_id VARCHAR(255) NOT NULL UNIQUE,

    goal VARCHAR(50) NOT NULL,
    level VARCHAR(50) NOT NULL,
    profile VARCHAR(50) NOT NULL,

    days_per_week INT NOT NULL,

    min_minutes INT NOT NULL,
    max_minutes INT NOT NULL
);

CREATE TABLE user_profile_equipments (
    user_profile_id BIGINT NOT NULL,
    equipment VARCHAR(50) NOT NULL,

    CONSTRAINT fk_user_profile_equipment
     FOREIGN KEY (user_profile_id)
         REFERENCES user_profiles(id)
         ON DELETE CASCADE,

    CONSTRAINT unique_user_profile_equipment
     UNIQUE (user_profile_id, equipment)
);

CREATE TABLE user_workout_schedules (
    id BIGSERIAL PRIMARY KEY,
    keycloak_id VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE user_workout_schedule_days (
    schedule_id BIGINT NOT NULL,
    training_day VARCHAR(20) NOT NULL,

    CONSTRAINT fk_user_schedule_days
        FOREIGN KEY (schedule_id)
            REFERENCES user_workout_schedules(id)
            ON DELETE CASCADE,

    CONSTRAINT unique_schedule_day
        UNIQUE (schedule_id, training_day)
);