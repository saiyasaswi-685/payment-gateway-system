-- This file automatically adds the Test Merchant to the database on startup
INSERT INTO merchants (id, name, api_key, api_secret) 
VALUES ('550e8400-e29b-41d4-a716-446655440000', 'Test Merchant', 'partnr_test_key', 'partnr_test_secret')
ON CONFLICT (api_key) DO NOTHING;