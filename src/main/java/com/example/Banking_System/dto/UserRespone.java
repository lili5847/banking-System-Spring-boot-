package com.example.Banking_System.dto;
import com.example.Banking_System.entity.User;

public record UserRespone(Long id, String fullName, String email, String phoneNumber) {
    public static UserRespone fromUserEntity(User user) {
        return new UserRequest(user.getId(), user.getFullName(), user.getEmial(), user.PhoneNumber())
    }
}
