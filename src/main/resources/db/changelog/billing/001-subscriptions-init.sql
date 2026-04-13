CREATE TABLE subscriptions (
    id UUID PRIMARY KEY,
    keycloak_id TEXT NOT NULL,
    plan_type VARCHAR(50),
    status VARCHAR(50),
    expires_at TIMESTAMP WITH TIME ZONE,
    trial_limit INTEGER,
    trial_used INTEGER
);