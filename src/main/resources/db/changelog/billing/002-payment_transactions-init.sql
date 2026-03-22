CREATE TABLE payment_transactions(
    id UUID PRIMARY KEY,
    keycloak_id TEXT NOT NULL,
    provider VARCHAR(50) NOT NULL,
    product_id VARCHAR(255),
    status VARCHAR(50) NOT NULL,
    provider_transaction_id TEXT,
    created_at TIMESTAMP
);