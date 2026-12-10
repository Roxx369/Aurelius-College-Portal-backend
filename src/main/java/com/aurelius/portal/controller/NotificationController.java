package com.aurelius.portal.controller;

import com.aurelius.portal.dto.ApiResponse;
import com.aurelius.portal.model.NotificationItem;
import com.aurelius.portal.repository.NotificationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository notificationRepository;

    public NotificationController(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<NotificationItem>>> getNotifications() {
        return ResponseEntity.ok(ApiResponse.ok(notificationRepository.findAllByOrderByIdDesc()));
    }

    @PostMapping("/mark-all-read")
    @Transactional
    public ResponseEntity<ApiResponse<Void>> markAllRead() {
        notificationRepository.markAllAsRead();
        return ResponseEntity.ok(ApiResponse.ok("All notifications marked as read", null));
    }
}
