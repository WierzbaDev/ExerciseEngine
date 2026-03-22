CREATE TABLE exercise_stats (
    id BIGINT PRIMARY KEY,
    keycloak_id TEXT NOT NULL,
    exercise_definition_id BIGINT,
    date DATE,
    weight DOUBLE PRECISION,
    reps INTEGER,
    volume DOUBLE PRECISION
);

CREATE INDEX idx_exercise_stats_user_exercise_date ON exercise_stats(keycloak_id, exercise_definition_id, date);
