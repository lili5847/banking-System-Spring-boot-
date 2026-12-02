package com.example.Banking_System.repository;

import com.example.Banking_System.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Integer> {

    Optional<Account> findByid (Integer id);


}
