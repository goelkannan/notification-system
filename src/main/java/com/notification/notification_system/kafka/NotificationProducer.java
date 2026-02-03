package com.notification.notification_system.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "notification-topic";

    public void send(NotificationEvent event) {
        kafkaTemplate.send(TOPIC, event.getUserId().toString(), event);
    }
}
