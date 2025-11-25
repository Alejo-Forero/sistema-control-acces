CREATE DATABASE "LoginDB";
CREATE DATABASE "AccessControlDB";
CREATE DATABASE "ReportDB";

\c "LoginDB";

CREATE TABLE IF NOT EXISTS login (
                                     id SERIAL PRIMARY KEY,
                                     user_id BIGINT NOT NULL UNIQUE,
                                     password VARCHAR(255) NOT NULL,
    is_locked BOOLEAN DEFAULT FALSE,
    lock_expiration TIMESTAMP,
    failed_attempts INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX idx_user_id ON login(user_id);

\c "AccessControlDB";

CREATE TABLE IF NOT EXISTS access_control (
                                              id SERIAL PRIMARY KEY,
                                              employee_id VARCHAR(50) NOT NULL,
    access_datetime TIMESTAMP NOT NULL,
    access_type VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX idx_employee_id ON access_control(employee_id);
CREATE INDEX idx_access_datetime ON access_control(access_datetime);

CREATE TABLE IF NOT EXISTS alert (
                                     id VARCHAR(50) PRIMARY KEY,
    timestamp TIMESTAMP NOT NULL,
    description TEXT NOT NULL,
    code VARCHAR(50) NOT NULL,
    severity VARCHAR(20) DEFAULT 'MEDIUM',
    user_id VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE INDEX idx_alert_timestamp ON alert(timestamp);
CREATE INDEX idx_alert_code ON alert(code);

\c "ReportDB";

