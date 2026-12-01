package com.notifyx.notifyx_api.service.Impl;

import com.notifyx.notifyx_api.dto.request.CreateNotificationRequest;
import com.notifyx.notifyx_api.dto.response.CreateNotificationResponse;
import com.notifyx.notifyx_api.dto.response.NotificationResponse;
import com.notifyx.notifyx_api.entity.Notification;
import com.notifyx.notifyx_api.enums.NotificationPriority;
import com.notifyx.notifyx_api.enums.NotificationStatus;
import com.notifyx.notifyx_api.repository.NotificationRepository;
import com.notifyx.notifyx_api.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    @Override
    public NotificationResponse getNotificationById(UUID notificationId) {
        return null;
    }

    @Override
    public CreateNotificationResponse createNotification(CreateNotificationRequest request) {
        Notification entity = mapToEntity(request);

        Notification notification = notificationRepository.save(entity);

        CreateNotificationResponse response = mapToCreateNotificationResponse(notification);

        return response;
    }

    private Notification mapToEntity(CreateNotificationRequest request) {
        Notification entity = new Notification();
        entity.setRecipient(request.getRecipient());
        entity.setChannel(request.getChannel());
        entity.setSubject(request.getSubject());
        entity.setMessage(request.getMessage());
        entity.setPriority(request.getPriority()!=null ? request.getPriority() : NotificationPriority.NORMAL);
        entity.setStatus(NotificationStatus.ACCEPTED);
        return entity;
    }

    private CreateNotificationResponse mapToCreateNotificationResponse(Notification notification) {
        CreateNotificationResponse response = new CreateNotificationResponse(
                notification.getNotificationId(),
                notification.getStatus(),
                notification.getCreatedAt(),
                "Notification created successfully"
        );
        return response;
    }
}
