package com.citi_zens.payment_service.dto;

public class PaymentNotification {
    private String accountId;
    private String email;
    private Double amount;
    private String status;
    private String transactionId;
    private long timestamp;

    public PaymentNotification() {
    }

    public PaymentNotification(String accountId, String email, Double amount, 
                              String status, String transactionId, long timestamp) {
        this.accountId = accountId;
        this.email = email;
        this.amount = amount;
        this.status = status;
        this.transactionId = transactionId;
        this.timestamp = timestamp;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}

