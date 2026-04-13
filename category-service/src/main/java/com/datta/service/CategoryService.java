package com.datta.service;

import com.datta.dto.SalonDTO;
import com.datta.modal.Category;

import java.util.Set;

public interface CategoryService {
    Category saveCategory(Category category, SalonDTO salonDTO);
    Set<Category> getAllCategoryBySalon(Long id);
    Category getCategoryById(Long id) throws Exception;
    void deleteCategoryById(Long id, Long salonId) throws Exception;
    Category findByIdAndSalonId(Long id, Long salonId) throws Exception;
}
