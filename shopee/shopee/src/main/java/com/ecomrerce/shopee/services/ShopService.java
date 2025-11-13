package com.ecomrerce.shopee.services;

import com.ecomrerce.shopee.dtos.CategoryDTO;
import com.ecomrerce.shopee.models.Category;
import com.ecomrerce.shopee.repositories.CategoryRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ShopService {

    private static final Logger log = LogManager.getLogger(ShopService.class);
    private final CategoryRepository categoryRepository;

    public ShopService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public boolean addCategory(String categoryName, String categoryCode ) {
        try {
            Category category = new Category();
            category.setCategoryCode(categoryCode);
            category.setCategoryName(categoryName);
            category.setActive(true);
            category.setCreatedDate(new Date());
            category.setUpdatedDate(new Date());

            categoryRepository.save(category);
            return  true;
        } catch (Exception e) {
            log.error("Exception Occurred at Add Category", e);
            return false;
        }

    }

    public List<CategoryDTO> getCategories() {
        List<CategoryDTO> categoryDTOS = new ArrayList<>();
        try {
            List<Category> categories = categoryRepository.findAll();
            categories.forEach(category -> {
                categoryDTOS.add(new CategoryDTO(category.getId(), category.getCategoryName(), category.getCategoryCode()));
            });

        } catch (Exception e) {
            log.error("Exception Occurred at Add Category", e);
        }

        return  categoryDTOS;
    }
}
