CREATE TABLE payments
(
    id BIGSERIAL PRIMARY KEY,
    enrollment_id BIGINT NOT NULL,
    amount DECIMAL(16,2) NOT NULL,
    status VARCHAR(40) DEFAULT 'APPROVED',
    paid_at TIMESTAMP(6) without TIME ZONE DEFAULT now()
);
