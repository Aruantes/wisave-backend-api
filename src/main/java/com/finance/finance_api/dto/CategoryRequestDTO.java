package com.finance.finance_api.dto;

public class CategoryRequestDTO {
    private String name;
    private String type;
    private String hexColor;
    private Boolean essential;

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    
    public String getType() {return type;}
    public void setType(String type) {this.type = type;}
    
    public String getHexColor() {return hexColor;}
    public void setHexColor(String hexColor) {this.hexColor = hexColor;}
    
    public Boolean getEssential() {return essential;}
    public void setEssential(Boolean essential) {this.essential = essential;}
}