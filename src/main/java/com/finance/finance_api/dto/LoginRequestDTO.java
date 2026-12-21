package com.finance.finance_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Locale;

public record LoginRequestDTO(
        @NotBlank(message = "Email is required") @Email(message = "Invalid email format") String email,

        @NotBlank(message = "Password is required") String password) {
    public LoginRequestDTO {
        if (email != null) {
            email = email.strip().toLowerCase(Locale.ROOT);
        }
    }
}
