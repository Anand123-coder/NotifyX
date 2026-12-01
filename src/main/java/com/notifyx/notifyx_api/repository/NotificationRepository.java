package com.notifyx.notifyx_api.repository;

import com.notifyx.notifyx_api.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, UUID> {
}
