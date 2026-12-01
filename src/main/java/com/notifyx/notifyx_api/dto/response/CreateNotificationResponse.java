package com.notifyx.notifyx_api.dto.response;

import com.notifyx.notifyx_api.enums.NotificationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class CreateNotificationResponse {

    private UUID notificationId;
    private NotificationStatus status;
    private Instant createdAt;
    private String message;
}
