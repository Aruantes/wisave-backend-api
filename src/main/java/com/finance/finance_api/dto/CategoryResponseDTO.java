package com.finance.finance_api.dto;

import com.finance.finance_api.model.Category;

public record CategoryResponseDTO(
        Long id,
        String name,
        String type,
        String hexColor,
        Boolean essential) {

    public CategoryResponseDTO(Category category) {
        this(
                category.getId(),
                category.getName(),
                category.getType().name(),
                category.getHexColor(),
                category.getEssential());
    }
}
