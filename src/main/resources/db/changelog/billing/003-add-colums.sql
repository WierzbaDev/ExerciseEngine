ALTER TABLE payment_transactions
    ADD COLUMN expiry_at TIMESTAMP WITH TIME ZONE,
    ADD COLUMN payment_state INTEGER,
    ADD COLUMN updated_at TIMESTAMP WITH TIME ZONE;