package com.citi_zens.payment_service.dto;

public class BalanceResponse {
    private String accountId;
    private Double balance;

    public BalanceResponse() {
    }

    public BalanceResponse(String accountId, Double balance) {
        this.accountId = accountId;
        this.balance = balance;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}

