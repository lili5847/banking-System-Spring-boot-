package com.example.Banking_System.repository;

import com.example.Banking_System.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<User, Long> {
}
