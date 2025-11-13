package com.ecomrerce.shopee.controllers;

import com.ecomrerce.shopee.dtos.CategoryDTO;
import com.ecomrerce.shopee.models.Category;
import com.ecomrerce.shopee.services.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/shop")
@RestController
public class TestController {
//    Field Injection
//    @Autowired
//    private ShopService shopService;

    private final ShopService shopService;

    public TestController(ShopService shopService) {
        this.shopService = shopService;
    }

    @GetMapping("/test")
    public String message() {
        return "Test controller is working fine";
    }

    @PostMapping("/add-category")
    public ResponseEntity<String> addCategory(@RequestParam String name, @RequestParam String code) {
        boolean result = shopService.addCategory(name, code);
        if(result) {
            return new ResponseEntity<>("Category Added", HttpStatusCode.valueOf(201));
        } else {
            return new ResponseEntity<>("Failed to create Category", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/get-all-categories")
    public ResponseEntity<List<CategoryDTO>> getCategories() {
        List<CategoryDTO> categoryDTOS = shopService.getCategories();

        return new ResponseEntity<>(categoryDTOS, HttpStatus.OK);
    }
}
