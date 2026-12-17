package com.example.Banking_System.service.impl;

import com.example.Banking_System.dto.UserRequest;
import com.example.Banking_System.dto.UserResponse;
import com.example.Banking_System.entity.User;
import com.example.Banking_System.repository.UserRepository;
import com.example.Banking_System.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User user = new User();
        user.setFullName(userRequest.fullName());
        user.setEmail(userRequest.email());
        user.setPhoneNumber(userRequest.phoneNumber());
        return UserResponse.fromUserEntity(userRepository.save(user));
    }

    @Override
    public List<UserResponse> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::fromUserEntity)
                .toList();
    }

    @Override
    public UserResponse getUserById(Long id) {
        return UserResponse.fromUserEntity(findUserById(id));
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest userRequest) {
        User existingUser = findUserById(id);
        existingUser.setFullName(userRequest.fullName());
        existingUser.setEmail(userRequest.email());
        existingUser.setPhoneNumber(userRequest.phoneNumber());
        return UserResponse.fromUserEntity(userRepository.save(existingUser));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.delete(findUserById(id));
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found with id: " + id));
    }
}