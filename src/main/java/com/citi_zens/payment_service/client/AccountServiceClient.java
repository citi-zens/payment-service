package com.citi_zens.payment_service.client;

import com.citi_zens.payment_service.dto.BalanceResponse;
import com.citi_zens.payment_service.dto.EmailResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class AccountServiceClient {

    private static final Logger log = LoggerFactory.getLogger(AccountServiceClient.class);

    private final RestTemplate restTemplate;
    private final String accountServiceUrl;

    public AccountServiceClient(RestTemplate restTemplate,
                                @Value("${account.service.url}") String accountServiceUrl) {
        this.restTemplate = restTemplate;
        this.accountServiceUrl = accountServiceUrl;
    }

    public BalanceResponse getBalance(String accountId) {
        String url = accountServiceUrl + "/api/account/" + accountId + "/balance";
        log.info("Calling Account Service - Get Balance: {}", url);
        return restTemplate.getForObject(url, BalanceResponse.class);
    }

    public EmailResponse getEmail(String accountId) {
        String url = accountServiceUrl + "/api/account/" + accountId + "/email";
        log.info("Calling Account Service - Get Email: {}", url);
        return restTemplate.getForObject(url, EmailResponse.class);
    }

    public void updateBalance(String accountId, Double newBalance) {
        String url = accountServiceUrl + "/api/account/" + accountId + "/balance";
        log.info("Calling Account Service - Update Balance: {} with new balance: {}", url, newBalance);
        restTemplate.put(url, newBalance);
    }
}

