package com.notifyx.notifyx_api.enums;

import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;

public enum NotificationPriority {
    LOW,
    @JsonEnumDefaultValue
    NORMAL,
    HIGH
}
