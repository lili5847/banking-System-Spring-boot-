package com.example.Banking_System.service;

import com.example.Banking_System.entity.Account;
import com.example.Banking_System.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public Account saveAccount(Account account) {
        return accountRepository.save(account);
    }

    public List<Account> getAll(){
        return accountRepository.findAll();
    }

    public Optional<Account> getAccountById(Integer id) {
        return accountRepository.findById(id);
    }

    public Account updateAccount(Integer id, Account account) {
        Account exitAccount  = accountRepository.findByid(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        exitAccount.setAccountName(account.getAccountName());
        exitAccount.setBalance(account.getBalance());

        return accountRepository.save(exitAccount);
    }

    public void deleteAccount(Integer id) {
        Account exitAccount = accountRepository.findByid(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        accountRepository.delete(exitAccount);
    }
}
