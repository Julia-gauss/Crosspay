package com.julia.crosspay.dto;

import java.math.BigDecimal;

public class TransferResponse {

    private BigDecimal amountSent;
    private BigDecimal exchangeRate;
    private BigDecimal serviceFee;
    private BigDecimal iof;
    private BigDecimal amountReceived;
    private String sourceCurrency;
    private String targetCurrency;

    public TransferResponse() {
    }

    public TransferResponse(BigDecimal amountSent,
                            BigDecimal exchangeRate,
                            BigDecimal serviceFee,
                            BigDecimal iof,
                            BigDecimal amountReceived,
                            String sourceCurrency,
                            String targetCurrency) {
        this.amountSent = amountSent;
        this.exchangeRate = exchangeRate;
        this.serviceFee = serviceFee;
        this.iof = iof;
        this.amountReceived = amountReceived;
        this.sourceCurrency = sourceCurrency;
        this.targetCurrency = targetCurrency;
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

    public String getSourceCurrency() {
        return sourceCurrency;
    }

    public void setSourceCurrency(String sourceCurrency) {
        this.sourceCurrency = sourceCurrency;
    }

    public String getTargetCurrency() {
        return targetCurrency;
    }

    public void setTargetCurrency(String targetCurrency) {
        this.targetCurrency = targetCurrency;
    }
}