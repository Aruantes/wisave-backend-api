package com.finance.finance_api.controller;

import com.finance.finance_api.dto.CategoryRequestDTO;
import com.finance.finance_api.dto.CategoryResponseDTO;
import com.finance.finance_api.model.Category;
import com.finance.finance_api.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController 
@RequestMapping ("/categories")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponseDTO> createCategory(@RequestBody CategoryRequestDTO data){
       Category nerCategory = categoryService.createCategory(data);
       return ResponseEntity.status(HttpStatus.CREATED).body(new CategoryResponseDTO(nerCategory));
    }

    @GetMapping 
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        List<CategoryResponseDTO> responseDTOs = categoryService.getAllCategories().stream()
                .map(CategoryResponseDTO::new)
                .toList();
        return ResponseEntity.ok(responseDTOs);
    }

}
