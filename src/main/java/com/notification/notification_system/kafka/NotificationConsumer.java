package com.notification.notification_system.kafka;

import com.notification.notification_system.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationConsumer {

    private final NotificationService notificationService;

    @KafkaListener(topics = "notification-topic")
    public void consume(NotificationEvent event) {
        notificationService.process(event);
    }
}
