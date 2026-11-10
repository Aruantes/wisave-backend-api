package com.finance.finance_api.service;

import com.finance.finance_api.dto.CategoryRequestDTO;
import com.finance.finance_api.model.Category;
import com.finance.finance_api.model.TransactionType;
import com.finance.finance_api.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Service
public class CategoryService {
    
    @Autowired
    private CategoryRepository categoryRepository;

    public Category createCategory(CategoryRequestDTO data) {
        Category category = new Category();
        category.setName(data.getName());
        category.setType(TransactionType.valueOf(data.getType()));
        category.setHexColor(data.getHexColor());
        category.setEssential(data.getEssential());

        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

}
