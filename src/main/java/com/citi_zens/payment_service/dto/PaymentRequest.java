package com.citi_zens.payment_service.dto;

public class PaymentRequest {
    private String accountId;
    private Double amount;
    private String description;

    public PaymentRequest() {
    }

    public PaymentRequest(String accountId, Double amount, String description) {
        this.accountId = accountId;
        this.amount = amount;
        this.description = description;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

