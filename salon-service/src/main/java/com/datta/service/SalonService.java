package com.datta.service;

import com.datta.modal.Salon;
import com.datta.payload.SalonDTO;
import com.datta.payload.UserDTO;

import java.util.List;

public interface SalonService {

     Salon createSalon(SalonDTO salon, UserDTO user);
     Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId) throws Exception;
     List<Salon> getAllSalons();
     Salon getSalonById(Long salonId) throws Exception;
     Salon getSalonByOwnerId(Long ownerId) throws Exception;
     List<Salon> searchSalonByCity(String city);


}
