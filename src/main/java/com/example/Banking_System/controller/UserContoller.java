package com.example.Banking_System.controller;

import com.example.Banking_System.dto.CustomerRespone;
import com.example.Banking_System.dto.UserRequest;
import com.example.Banking_System.dto.UserRespone;
import com.example.Banking_System.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Users")
public class UserContoller {
    private final UserService userService;

    public UserContoller(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserRespone createUser(@RequestBody UserRequest userRequest) {
        return userService.createUser(userRequest);
    }

    @GetMapping
    public List<UserRespone> getAll() {
        return userService.getAllUser();
    }

    @GetMapping("/{id}")
    public CustomerRespone findById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserRespone updateAccount(@PathVariable Long id, @RequestBody UserRequest userRequest) {
        return userService.updateUser(id, userRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
