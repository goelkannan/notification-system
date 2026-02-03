package com.notification.notification_system.kafka;

import lombok.Data;

import java.util.UUID;

@Data
public class NotificationEvent {
    private UUID userId;
    private String title;
    private String message;
    private String type;
}
