package com.finance.finance_api.service;

import com.finance.finance_api.dto.CategoryRequestDTO;
import com.finance.finance_api.model.Category;
import com.finance.finance_api.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    
    private CategoryRepository categoryRepository;
    
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(CategoryRequestDTO data) {
        Category category = new Category();
        category.setName(data.name());
        category.setType(data.type());
        category.setHexColor(data.hexColor());
        category.setEssential(data.essential());

        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

}
