package com.notifyx.notifyx_api.dto.response;

import com.notifyx.notifyx_api.enums.NotificationChannel;
import com.notifyx.notifyx_api.enums.NotificationPriority;
import com.notifyx.notifyx_api.enums.NotificationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;


@Getter
@AllArgsConstructor
public class NotificationResponse {

        private UUID notificationId;
        private String recipient;
        private NotificationChannel channel;
        private String subject;
        private String message;
        private NotificationPriority priority;
        private NotificationStatus status;
        private Instant createdAt;
        private Instant  updatedAt;


}
