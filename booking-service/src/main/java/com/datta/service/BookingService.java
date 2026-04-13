package com.datta.service;

import com.datta.domain.BookingStatus;
import com.datta.dto.BookingRequest;
import com.datta.dto.SalonDTO;
import com.datta.dto.ServiceDTO;
import com.datta.dto.UserDTO;
import com.datta.modal.Booking;
import com.datta.modal.PaymentOrder;
import com.datta.modal.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {

    Booking createBooking(BookingRequest booking,
                          UserDTO ser,
                          SalonDTO salon,
                          Set<ServiceDTO> serviceDTOSet) throws Exception;
    List<Booking> getBookingsByCustomer(Long customerId);
    List<Booking> getBookingsBySalon(Long salonId);
    Booking getBookingById(Long id) throws Exception;
    Booking updateBooking(Long bookingId, BookingStatus status) throws Exception;
    List<Booking> getBookingsByDate(LocalDate date, Long salonId);
    SalonReport getSalonReport(Long salonId);
    Booking bookingSuccess(PaymentOrder paymentOrder) throws Exception;
}
