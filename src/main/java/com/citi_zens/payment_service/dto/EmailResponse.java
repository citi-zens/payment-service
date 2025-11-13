package com.citi_zens.payment_service.dto;

public class EmailResponse {
    private String accountId;
    private String email;

    public EmailResponse() {
    }

    public EmailResponse(String accountId, String email) {
        this.accountId = accountId;
        this.email = email;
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
}

