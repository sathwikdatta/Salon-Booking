package com.datta.service.impl;



import com.datta.payload.dto.BookingDTO;
import com.datta.mapper.NotificationMapper;
import com.datta.modal.Notification;
import com.datta.payload.dto.NotificationDTO;
import com.datta.repository.NotificationRepository;
import com.datta.service.NotificationService;
import com.datta.service.client.BookingFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final BookingFeignClient bookingFeignClient;

    @Override
    public NotificationDTO createNotification(Notification notification) throws Exception {

        Notification savedNotification = notificationRepository.save(notification);

         BookingDTO bookingDTO = bookingFeignClient.getBookingsById(
                 savedNotification.getBookingId()).getBody();

         NotificationDTO notificationDTO = NotificationMapper.toDTO(
                 savedNotification, bookingDTO);


        return notificationDTO;
    }

    @Override
    public List<Notification> getAllNotificationsByUserId(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    @Override
    public List<Notification> getAllNotificationsBySalonId(Long salonId) {
        return notificationRepository.findBySalonId(salonId);
    }

    @Override
    public Notification makeNotificationAsRead(Long notificationId) throws Exception {
        return notificationRepository.findById(notificationId).map(
                notification -> {
                    notification.setIsRead(true);
                    return notificationRepository.save(notification);
                }
        ).orElseThrow(()-> new Exception("Notification not found"));
    }
}
