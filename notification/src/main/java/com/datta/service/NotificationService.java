package com.datta.service;

import com.datta.modal.Notification;
import com.datta.payload.dto.NotificationDTO;

import java.awt.print.Pageable;
import java.util.List;

public interface NotificationService {

    NotificationDTO createNotification(Notification notificationDTO) throws Exception;
    List<Notification> getAllNotificationsByUserId(Long userId);
    List<Notification> getAllNotificationsBySalonId(Long salonId);
    Notification makeNotificationAsRead(Long notificationId) throws Exception;

}
