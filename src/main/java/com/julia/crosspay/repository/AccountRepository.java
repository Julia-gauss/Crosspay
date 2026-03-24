package com.julia.crosspay.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.julia.crosspay.model.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {
}