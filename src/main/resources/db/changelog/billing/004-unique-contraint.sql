ALTER TABLE payment_transactions
    ADD CONSTRAINT unique_provider_tx UNIQUE (provider_transaction_id);