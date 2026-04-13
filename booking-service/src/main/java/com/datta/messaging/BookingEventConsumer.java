package com.datta.messaging;

import com.datta.modal.PaymentOrder;
import com.datta.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookingEventConsumer {

    private final BookingService bookingService;

    @RabbitListener(queues = "booking-queue")
    public void bookingUpdateLister(PaymentOrder paymentOrder) throws Exception {
        bookingService.bookingSuccess(paymentOrder);

    }
}
