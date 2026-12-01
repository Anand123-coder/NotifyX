package com.notifyx.notifyx_api.dto.request;

import com.notifyx.notifyx_api.enums.NotificationChannel;
import com.notifyx.notifyx_api.enums.NotificationPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateNotificationRequest {

    @NotBlank
    private String recipient;

    @NotNull
    private NotificationChannel channel;

    private String subject;

    @NotBlank
    private String message;

    private NotificationPriority priority;
}
