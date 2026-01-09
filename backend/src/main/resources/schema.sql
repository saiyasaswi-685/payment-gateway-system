-- Creates the table with the exact fields required by the instructions
CREATE TABLE IF NOT EXISTS merchants (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    api_key VARCHAR(64) NOT NULL UNIQUE,
    api_secret VARCHAR(64) NOT NULL,
    webhook_url TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Seeds the Test Merchant credentials required for evaluation
INSERT INTO merchants (id, name, email, api_key, api_secret)
VALUES (
    '550e8400-e29b-41d4-a716-446655440000', 
    'Test Merchant', 
    'test@example.com', 
    'key_test_abc123', 
    'secret_test_xyz789'
)
ON CONFLICT (email) DO NOTHING;