package com.datta.controller;

import com.datta.modal.ServiceOffering;
import com.datta.payload.CategoryDTO;
import com.datta.payload.SalonDTO;
import com.datta.payload.ServiceDTO;
import com.datta.repository.ServiceOfferingRepository;
import com.datta.service.ServiceOfferingService;
import com.datta.service.client.CategoryFeignClient;
import com.datta.service.client.SalonFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {
    private final ServiceOfferingService serviceOfferingService;
    private final SalonFeignClient salonFeignClient;
    private final CategoryFeignClient categoryFeignClient;

    @PostMapping
    public ResponseEntity<ServiceOffering> createService(
            @RequestBody ServiceDTO serviceDTO,
            @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDTO salonDTO = salonFeignClient.getSalonByOwnerId(jwt).getBody();

        CategoryDTO categoryDTO = categoryFeignClient.getCategoriesByIdsAndSalon(serviceDTO.getCategory(), salonDTO.getId()).getBody();


        ServiceOffering serviceOfferings = serviceOfferingService.
                createService(salonDTO, serviceDTO, categoryDTO);

        return ResponseEntity.ok(serviceOfferings);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceOffering> updateService(
            @PathVariable Long id,
            @RequestBody ServiceOffering serviceOffering) throws Exception {


        ServiceOffering serviceOfferings = serviceOfferingService.
                updateService(id, serviceOffering);
        return ResponseEntity.ok(serviceOfferings);
    }
}
