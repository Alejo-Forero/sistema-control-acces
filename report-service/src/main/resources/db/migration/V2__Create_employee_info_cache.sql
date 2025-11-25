CREATE TABLE employee_info_cache (
                                     document VARCHAR(50) PRIMARY KEY,
                                     firstname VARCHAR(100) NOT NULL,
                                     lastname VARCHAR(100) NOT NULL,
                                     email VARCHAR(100),
                                     phone VARCHAR(20),
                                     status BOOLEAN DEFAULT true,
                                     last_updated TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Index for active employees
CREATE INDEX idx_employee_status ON employee_info_cache(status);

-- Comments
COMMENT ON TABLE employee_info_cache IS 'Denormalized employee data cache for report generation';
COMMENT ON COLUMN employee_info_cache.document IS 'Employee document (primary key)';
COMMENT ON COLUMN employee_info_cache.status IS 'Employee active status';
COMMENT ON COLUMN employee_info_cache.last_updated IS 'Last synchronization timestamp';