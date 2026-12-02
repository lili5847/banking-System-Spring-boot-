package com.example.Banking_System.dto;

import java.math.BigDecimal;

public record AccountRequest(
        String accountName,
        BigDecimal balance
) {
}
