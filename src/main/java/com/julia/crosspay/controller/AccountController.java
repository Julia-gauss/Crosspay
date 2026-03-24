package com.julia.crosspay.controller;

import com.julia.crosspay.dto.CreateAccountRequest;
import com.julia.crosspay.model.Account;
import com.julia.crosspay.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public Account createAccount(@Valid @RequestBody CreateAccountRequest request) {
        return accountService.createAccount(request);
    }

    @GetMapping
    public List<Account> listAccounts() {
        return accountService.listAccounts();
    }
}