INSERT INTO employee_info_cache (document, firstname, lastname, email, phone, status)
VALUES
    ('1052345678', 'Juan', 'Pérez', 'juan.perez@empresa.com.co', '3101234567', true),
    ('1098765432', 'María', 'García', 'maria.garcia@empresa.com.co', '3209876543', true)
    ON CONFLICT (document) DO NOTHING;

-- Insert sample access data
INSERT INTO access_read_model (employee_id, check_in_time, check_out_time, duration_minutes)
VALUES
    ('1052345678', CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 450),
    ('1098765432', CURRENT_TIMESTAMP - INTERVAL '7 hours', CURRENT_TIMESTAMP - INTERVAL '1 hour', 360)
    ON CONFLICT DO NOTHING;