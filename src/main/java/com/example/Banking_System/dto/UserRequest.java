package com.example.Banking_System.dto;

import lombok.Builder;

    @Builder
    public record UserRequest (Long id, String fullName, String email, String phoneNumber) {}

