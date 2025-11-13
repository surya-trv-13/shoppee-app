package com.ecomrerce.shopee.repositories;

import com.ecomrerce.shopee.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long > {
}
