package com.citi_zens.payment_service.dto;

public class PaymentResponse {
    private String transactionId;
    private String status;
    private String message;
    private Double remainingBalance;

    public PaymentResponse() {
    }

    public PaymentResponse(String transactionId, String status, String message, Double remainingBalance) {
        this.transactionId = transactionId;
        this.status = status;
        this.message = message;
        this.remainingBalance = remainingBalance;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Double getRemainingBalance() {
        return remainingBalance;
    }

    public void setRemainingBalance(Double remainingBalance) {
        this.remainingBalance = remainingBalance;
    }
}

