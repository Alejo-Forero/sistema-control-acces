CREATE TABLE access_read_model (
                                   id BIGSERIAL PRIMARY KEY,
                                   employee_id VARCHAR(50) NOT NULL,
                                   check_in_time TIMESTAMP NOT NULL,
                                   check_out_time TIMESTAMP,
                                   duration_minutes BIGINT,
                                   created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                   updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_employee_id ON access_read_model(employee_id);
CREATE INDEX idx_check_in_date ON access_read_model(check_in_time);
CREATE INDEX idx_employee_checkin ON access_read_model(employee_id, check_in_time);
CREATE INDEX idx_check_in_date_only ON access_read_model(DATE(check_in_time));

COMMENT ON TABLE access_read_model IS 'CQRS Read Model for access reports - stores projected access events';
COMMENT ON COLUMN access_read_model.employee_id IS 'Employee document identifier';
COMMENT ON COLUMN access_read_model.check_in_time IS 'Entry timestamp';
COMMENT ON COLUMN access_read_model.check_out_time IS 'Exit timestamp (nullable while employee is inside)';
COMMENT ON COLUMN access_read_model.duration_minutes IS 'Calculated duration in minutes';