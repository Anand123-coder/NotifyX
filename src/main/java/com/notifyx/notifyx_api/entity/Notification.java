package com.notifyx.notifyx_api.entity;

import com.notifyx.notifyx_api.enums.NotificationChannel;
import com.notifyx.notifyx_api.enums.NotificationPriority;
import com.notifyx.notifyx_api.enums.NotificationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID notificationId;


    @Column(nullable = false)
    private String recipient;


    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private NotificationChannel channel;

    private String subject;


    @Column(nullable = false,columnDefinition = "TEXT")
    private String message;


    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private NotificationPriority priority = NotificationPriority.NORMAL;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private NotificationStatus status = NotificationStatus.ACCEPTED;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant  updatedAt;


    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
}
