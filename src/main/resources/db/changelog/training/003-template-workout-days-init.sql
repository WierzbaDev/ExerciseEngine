--liquibase formatted sql

--changeset WierzbaDev:training-003

CREATE TABLE template_workout_days (
   id BIGSERIAL PRIMARY KEY,
   name VARCHAR(255),
   day_index INT,
   plan_template_id BIGINT,

   CONSTRAINT fk_template_workout_day
       FOREIGN KEY (plan_template_id)
           REFERENCES plan_templates(id)
           ON DELETE CASCADE
);