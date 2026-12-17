package com.example.Banking_System.dto;
import com.example.Banking_System.entity.User;

public record UserResponse(Long id, String fullName, String email, String phoneNumber)
{
    public static UserResponse  fromUserEntity(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber());

    }
}
