package com.notifyx.notifyx_api.service;

import com.notifyx.notifyx_api.dto.request.CreateNotificationRequest;
import com.notifyx.notifyx_api.dto.response.CreateNotificationResponse;
import com.notifyx.notifyx_api.dto.response.NotificationResponse;

import java.util.UUID;


public interface NotificationService {

    CreateNotificationResponse createNotification(CreateNotificationRequest request);
    NotificationResponse getNotificationById(UUID notificationId);
}
