package com.datta.service;

import com.datta.modal.ServiceOffering;
import com.datta.payload.CategoryDTO;
import com.datta.payload.SalonDTO;
import com.datta.payload.ServiceDTO;

import java.util.Set;

public interface ServiceOfferingService {
    ServiceOffering createService(SalonDTO salonDto,
                                                 ServiceDTO serviceDTO,
                                                 CategoryDTO categoryDTO);
    ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception;

    Set<ServiceOffering> getServiceBySalonId(Long salonId, Long categoryId);
    Set<ServiceOffering> getServiceByIds(Set<Long> ids);
    ServiceOffering getServiceById(Long id) throws Exception;
}
