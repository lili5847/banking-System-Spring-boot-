package com.example.Banking_System.dto;

import com.example.Banking_System.entity.Account;

import java.math.BigDecimal;

public record AccountResponse (
        Integer id,
        String accountName,
        BigDecimal balance
) {
    public static AccountResponse fromEntity(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
