package com.finance.finance_api.controller;

import com.finance.finance_api.dto.CategoryRequestDTO;
import com.finance.finance_api.dto.CategoryResponseDTO;
import com.finance.finance_api.model.Category;
import com.finance.finance_api.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController 
@RequestMapping ("/categories")
public class CategoryController {
    
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO data){
       Category newCategory = categoryService.createCategory(data);
       return ResponseEntity.status(HttpStatus.CREATED).body(new CategoryResponseDTO(newCategory));
    }

    @GetMapping 
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        List<CategoryResponseDTO> responseDTOs = categoryService.getAllCategories().stream()
                .map(CategoryResponseDTO::new)
                .toList();
        return ResponseEntity.ok(responseDTOs);
    }

}
