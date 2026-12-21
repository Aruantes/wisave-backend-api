package com.finance.finance_api.dto;

public record AuthResponseDTO(
        String token,
        String type) {
    public AuthResponseDTO(String token) {
        this(token, "Bearer");
    }
}
