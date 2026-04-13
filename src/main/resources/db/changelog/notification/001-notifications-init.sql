CREATE TABLE notifications(
    id BIGSERIAL PRIMARY KEY,
    keycloak_id TEXT NOT NULL,
    title TEXT NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now()
);

CREATE INDEX idx_notifications_user
    ON notifications(keycloak_id);

CREATE INDEX idx_notifications_user_read
    ON notifications(keycloak_id, is_read);