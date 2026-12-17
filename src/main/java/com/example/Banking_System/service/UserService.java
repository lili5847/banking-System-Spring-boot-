package com.example.Banking_System.service;

import com.example.Banking_System.dto.*;

import java.util.List;

public class UserService {
    CustomerRespone createUser(UserRequest userRequest);
    List<UserRespone> getAllCustomer();
    UserRespone getUserById(Long id);
    UserRespone updateUser(Long id, UserRequest userRequest);
    void deleteUser(Long id);

}
