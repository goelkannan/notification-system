package com.notification.notification_system.service;

import com.notification.notification_system.kafka.NotificationEvent;
import com.notification.notification_system.model.Notification;
import com.notification.notification_system.model.User;
import com.notification.notification_system.repository.NotificationRepository;
import com.notification.notification_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public void process(NotificationEvent event) {

        User user = userRepository.findById(event.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Notification notification = new Notification();
        notification.setUser(user);
        notification.setTitle(event.getTitle());
        notification.setMessage(event.getMessage());
        notification.setType(event.getType());
        notification.setRead(false);

        notificationRepository.save(notification);
    }
}
