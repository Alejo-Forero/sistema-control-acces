CREATE OR REPLACE VIEW v_daily_access_summary AS
SELECT
    DATE(arm.check_in_time) as access_date,
    arm.employee_id,
    eic.firstname,
    eic.lastname,
    arm.check_in_time,
    arm.check_out_time,
    CASE
    WHEN arm.check_out_time IS NULL THEN 'En instalaciones'
    ELSE CONCAT(
    FLOOR(EXTRACT(EPOCH FROM (arm.check_out_time - arm.check_in_time)) / 3600), ' horas y ',
    FLOOR((EXTRACT(EPOCH FROM (arm.check_out_time - arm.check_in_time)) % 3600) / 60), ' minutos'
    )
END as duration_formatted,
    arm.check_out_time IS NULL as checkout_pending
FROM access_read_model arm
LEFT JOIN employee_info_cache eic ON arm.employee_id = eic.document
ORDER BY arm.check_in_time DESC;

COMMENT ON VIEW v_daily_access_summary IS 'View for daily access reports with formatted duration';