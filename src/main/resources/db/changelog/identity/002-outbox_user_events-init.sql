CREATE TABLE outbox_user_events (
                                    id UUID PRIMARY KEY,
                                    event_type VARCHAR(255) NOT NULL,
                                    aggregate_id BIGINT NOT NULL,
                                    keycloak_id TEXT NOT NULL,
                                    payload TEXT,
                                    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                                    processed BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE INDEX idx_outbox_user_events_processed_created
    ON outbox_user_events(processed, created_at);