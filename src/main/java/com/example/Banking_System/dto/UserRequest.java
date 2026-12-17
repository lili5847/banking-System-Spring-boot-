package com.example.Banking_System.dto;

import lombok.Builder;

public class UserRequest {
    @Builder
    public record User (String fullName, String email, String phoneNumber) {}
}
