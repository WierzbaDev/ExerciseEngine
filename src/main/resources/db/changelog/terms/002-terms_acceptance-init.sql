CREATE TABLE terms_acceptances (
    id BIGSERIAL PRIMARY KEY,
    keycloak_id VARCHAR(255) NOT NULL,
    terms_id UUID NOT NULL,
    accepted_at TIMESTAMP WITH TIME ZONE NOT NULL,

    CONSTRAINT fk_terms_acceptances_terms
           FOREIGN KEY (terms_id)
           REFERENCES terms(id)
           ON DELETE RESTRICT,

    CONSTRAINT uk_terms_acceptances_user_terms
           UNIQUE (keycloak_id, terms_id)
);