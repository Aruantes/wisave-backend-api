package com.finance.finance_api.dto;

import com.finance.finance_api.model.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CategoryRequestDTO (
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    String name,

    @NotNull(message = "Type is required")
    TransactionType type,
   
    
    @Pattern(regexp = "^#([A-Fa-f0-9]{6})$", message = "The color must be in hexadecimal format (ex: #FF5733)")
    String hexColor,

    Boolean essential
){}