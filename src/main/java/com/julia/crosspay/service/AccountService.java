package com.julia.crosspay.service;

import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import com.julia.crosspay.dto.CreateAccountRequest;
import com.julia.crosspay.model.Account;
import com.julia.crosspay.model.User;
import com.julia.crosspay.repository.AccountRepository;
import com.julia.crosspay.repository.UserRepository;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountService(AccountRepository accountRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public Account createAccount(CreateAccountRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Account account = new Account();
        account.setOwner(user);
        account.setCurrency(request.getCurrency());
        account.setBalance(request.getBalance().setScale(2, RoundingMode.HALF_UP));

        return accountRepository.save(account);
    }

    public List<Account> listAccounts() {
        return accountRepository.findAll();
    }
}