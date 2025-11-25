package com.uptc.common.event;

public class EventType {
    public static final String USER_AUTHENTICATED = "USER_AUTHENTICATED";
    public static final String AUTHENTICATION_FAILED = "AUTHENTICATION_FAILED";
    public static final String USER_LOCKED = "USER_LOCKED";

    public static final String EMPLOYEE_CREATED = "EMPLOYEE_CREATED";
    public static final String EMPLOYEE_UPDATED = "EMPLOYEE_UPDATED";
    public static final String EMPLOYEE_DEACTIVATED = "EMPLOYEE_DEACTIVATED";

    public static final String CHECK_IN = "CHECK_IN";
    public static final String CHECK_OUT = "CHECK_OUT";
    public static final String ACCESS_DENIED = "ACCESS_DENIED";

    public static final String ALERT_CREATED = "ALERT_CREATED";

    private EventType() {}
}