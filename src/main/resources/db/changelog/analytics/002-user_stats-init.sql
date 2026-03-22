CREATE TABLE user_stats (
  id BIGINT PRIMARY KEY,
  keycloak_id TEXT,
  current_streak INTEGER,
  longest_streak INTEGER,
  last_workout DATE
);