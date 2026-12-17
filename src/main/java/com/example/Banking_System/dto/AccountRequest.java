package com.example.Banking_System.dto;

import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record AccountRequest(
        @NotBlank(message = "Account name is required")
        String accountName,
        @NotBlank(message = "Balance cannot be null")
        BigDecimal balance
) {
}
