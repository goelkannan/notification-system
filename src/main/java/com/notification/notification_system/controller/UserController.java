package com.notification.notification_system.controller;

import com.notification.notification_system.model.User;
import com.notification.notification_system.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository repository;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return repository.save(user);
    }
}
