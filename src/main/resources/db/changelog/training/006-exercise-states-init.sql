--liquibase formatted sql

--changeset WierzbaDev:training-006

CREATE TABLE exercise_states (
     id BIGSERIAL PRIMARY KEY,

     exercise_definition_id BIGINT NOT NULL,
     training_plan_id BIGINT,

     day_index INT,
     sets INT,

     current_load DOUBLE PRECISION,
     current_reps INT,

     increment_weight DOUBLE PRECISION,
     reps_increment INT,

     rep_range_min INT,
     rep_range_max INT,

     progression_type VARCHAR(50),

     CONSTRAINT fk_exercise_state_definition
         FOREIGN KEY (exercise_definition_id)
             REFERENCES exercise_definitions(id),

     CONSTRAINT fk_exercise_state_plan
         FOREIGN KEY (training_plan_id)
             REFERENCES training_plans(id)
             ON DELETE CASCADE

     CONSTRAINT fk_exercise_session_state
        FOREIGN KEY (exercise_state_id)
             REFERENCES exercise_states(id)
);

