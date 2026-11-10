package com.finance.finance_api.dto;

import com.finance.finance_api.model.Category;

public class CategoryResponseDTO {
    private Long id;
    private String name;
    private String type;
    private String hexColor;
    private Boolean essential;

    public CategoryResponseDTO(Category category) {
        this.id = category.getId();
        this.name = category.getName();
        this.type = category.getType().name();
        this.hexColor = category.getHexColor();
        this.essential = category.getEssential();
    }

    public long getId() {return id;}
    public String getName() {return name;}
    public String getType() {return type;}
    public String getHexColor() {return hexColor;}
    public Boolean getEssential() {return essential;}
}
