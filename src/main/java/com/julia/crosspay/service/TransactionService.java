package com.julia.crosspay.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.julia.crosspay.dto.TransferRequest;
import com.julia.crosspay.dto.TransferResponse;
import com.julia.crosspay.model.Account;
import com.julia.crosspay.model.Transaction;
import com.julia.crosspay.repository.AccountRepository;
import com.julia.crosspay.repository.TransactionRepository;

@Service
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final ExchangeRateService exchangeRateService;

    public TransactionService(AccountRepository accountRepository,
                              TransactionRepository transactionRepository,
                              ExchangeRateService exchangeRateService) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.exchangeRateService = exchangeRateService;
    }

    public TransferResponse transfer(TransferRequest request) {
        Account source = accountRepository.findById(request.getSourceAccountId())
                .orElseThrow(() -> new RuntimeException("Conta de origem não encontrada"));

        Account target = accountRepository.findById(request.getTargetAccountId())
                .orElseThrow(() -> new RuntimeException("Conta de destino não encontrada"));

        BigDecimal amount = request.getAmount();

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Valor inválido");
        }

        if (source.getId().equals(target.getId())) {
            throw new RuntimeException("A conta de origem e destino não podem ser a mesma");
        }

        if (source.getBalance() == null || source.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        BigDecimal exchangeRate = exchangeRateService.getExchangeRate(
                source.getCurrency(),
                target.getCurrency()
        );

        BigDecimal serviceFee = amount.multiply(BigDecimal.valueOf(0.02))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal iof = amount.multiply(BigDecimal.valueOf(0.011))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal netAmount = amount.subtract(serviceFee.add(iof));

        BigDecimal amountReceived = netAmount.multiply(exchangeRate)
                .setScale(2, RoundingMode.HALF_UP);

        source.setBalance(
                source.getBalance().subtract(amount).setScale(2, RoundingMode.HALF_UP)
        );

        if (target.getBalance() == null) {
            target.setBalance(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP));
        }

        target.setBalance(
                target.getBalance().add(amountReceived).setScale(2, RoundingMode.HALF_UP)
        );

        accountRepository.save(source);
        accountRepository.save(target);

        Transaction transaction = new Transaction(
                source,
                target,
                amount.setScale(2, RoundingMode.HALF_UP),
                exchangeRate.setScale(6, RoundingMode.HALF_UP),
                serviceFee,
                iof,
                amountReceived,
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);

        return new TransferResponse(
                amount.setScale(2, RoundingMode.HALF_UP),
                exchangeRate.setScale(6, RoundingMode.HALF_UP),
                serviceFee,
                iof,
                amountReceived,
                source.getCurrency().name(),
                target.getCurrency().name()
        );
    }
}