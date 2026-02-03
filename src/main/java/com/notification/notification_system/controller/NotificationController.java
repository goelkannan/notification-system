package com.notification.notification_system.controller;

import com.notification.notification_system.model.Notification;
import com.notification.notification_system.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationRepository repository;

    @GetMapping("/user/{userId}")
    public List<Notification> getByUser(@PathVariable UUID userId) {
        return repository.findByUser_Id(userId);
    }
}
