package com.julia.crosspay.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "source_account_id")
    private Account sourceAccount;

    @ManyToOne
    @JoinColumn(name = "target_account_id")
    private Account targetAccount;

    private BigDecimal amountSent;
    private BigDecimal exchangeRate;
    private BigDecimal serviceFee;
    private BigDecimal iof;
    private BigDecimal amountReceived;
    private LocalDateTime createdAt;

    public Transaction() {
    }

    public Transaction(Account sourceAccount,
                       Account targetAccount,
                       BigDecimal amountSent,
                       BigDecimal exchangeRate,
                       BigDecimal serviceFee,
                       BigDecimal iof,
                       BigDecimal amountReceived,
                       LocalDateTime createdAt) {
        this.sourceAccount = sourceAccount;
        this.targetAccount = targetAccount;
        this.amountSent = amountSent;
        this.exchangeRate = exchangeRate;
        this.serviceFee = serviceFee;
        this.iof = iof;
        this.amountReceived = amountReceived;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Account getSourceAccount() {
        return sourceAccount;
    }

    public void setSourceAccount(Account sourceAccount) {
        this.sourceAccount = sourceAccount;
    }

    public Account getTargetAccount() {
        return targetAccount;
    }

    public void setTargetAccount(Account targetAccount) {
        this.targetAccount = targetAccount;
    }

    public BigDecimal getAmountSent() {
        return amountSent;
    }

    public void setAmountSent(BigDecimal amountSent) {
        this.amountSent = amountSent;
    }

    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    public BigDecimal getServiceFee() {
        return serviceFee;
    }

    public void setServiceFee(BigDecimal serviceFee) {
        this.serviceFee = serviceFee;
    }

    public BigDecimal getIof() {
        return iof;
    }

    public void setIof(BigDecimal iof) {
        this.iof = iof;
    }

    public BigDecimal getAmountReceived() {
        return amountReceived;
    }

    public void setAmountReceived(BigDecimal amountReceived) {
        this.amountReceived = amountReceived;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}