package com.julia.crosspay.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class TransferRequest {

    @NotNull(message = "A conta de origem é obrigatória")
    private Long sourceAccountId;

    @NotNull(message = "A conta de destino é obrigatória")
    private Long targetAccountId;

    @NotNull(message = "O valor da transferência é obrigatório")
    @DecimalMin(value = "0.01", inclusive = true, message = "O valor da transferência deve ser maior que zero")
    private BigDecimal amount;

    public TransferRequest() {
    }

    public Long getSourceAccountId() {
        return sourceAccountId;
    }

    public void setSourceAccountId(Long sourceAccountId) {
        this.sourceAccountId = sourceAccountId;
    }

    public Long getTargetAccountId() {
        return targetAccountId;
    }

    public void setTargetAccountId(Long targetAccountId) {
        this.targetAccountId = targetAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}