\c "LoginDB"
INSERT INTO login (user_id, password, is_locked, failed_attempts)
VALUES (1001, '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', false, 0)
ON CONFLICT (user_id) DO NOTHING;
