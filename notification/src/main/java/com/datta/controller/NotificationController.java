package com.datta.controller;

import com.datta.mapper.NotificationMapper;
import com.datta.modal.Notification;
import com.datta.payload.dto.BookingDTO;
import com.datta.payload.dto.NotificationDTO;
import com.datta.service.NotificationService;
import com.datta.service.client.BookingFeignClient;
import com.datta.service.impl.NotificationServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final BookingFeignClient bookingFeignClient;

    @PostMapping
    public ResponseEntity<NotificationDTO> createNotification(
            @RequestBody Notification notification) throws Exception {

        return ResponseEntity.ok(notificationService.createNotification(notification));

    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NotificationDTO>> getNotificationByUserId(
            @PathVariable Long userId) throws Exception {

        List<Notification> notifications = notificationService.getAllNotificationsByUserId(userId);

        List<NotificationDTO> notificationDTOS  = notifications.stream()
                .map((notification -> {
                    BookingDTO bookingDTO = null;
                    try {
                        bookingDTO = bookingFeignClient.getBookingsById(notification.getBookingId()).getBody();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    return NotificationMapper.toDTO(notification, bookingDTO);
                })).collect(Collectors.toList());

        return ResponseEntity.ok(notificationDTOS);

    }

    @PutMapping("/{notificationId}/read")
    public ResponseEntity<NotificationDTO> markNotificationAsRead(
            @PathVariable Long notificationId) throws Exception {

        Notification notification = notificationService.makeNotificationAsRead(notificationId);

        BookingDTO bookingDTO = bookingFeignClient.getBookingsById(notification.getBookingId()).getBody();

        return ResponseEntity.ok(NotificationMapper.toDTO(notification, bookingDTO));

    }



}
