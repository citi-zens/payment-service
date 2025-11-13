package com.citi_zens.payment_service.service;

import com.citi_zens.payment_service.client.AccountServiceClient;
import com.citi_zens.payment_service.dto.BalanceResponse;
import com.citi_zens.payment_service.dto.EmailResponse;
import com.citi_zens.payment_service.dto.PaymentRequest;
import com.citi_zens.payment_service.dto.PaymentResponse;
import com.citi_zens.payment_service.kafka.NotificationProducer;
import org.springframework.stereotype.Service;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    private final AccountServiceClient accountServiceClient;
    private final NotificationProducer notificationProducer;

    public PaymentService(AccountServiceClient accountServiceClient,
                         NotificationProducer notificationProducer) {
        this.accountServiceClient = accountServiceClient;
        this.notificationProducer = notificationProducer;
    }

    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Processing payment for account: {}, amount: {}", 
                 request.getAccountId(), request.getAmount());

        // Step 1: Get current balance from Account Service (MS1)
        BalanceResponse balanceResponse = accountServiceClient.getBalance(request.getAccountId());
        log.info("Current balance: {}", balanceResponse.getBalance());

        // Step 2: Validate sufficient balance
        if (balanceResponse.getBalance() < request.getAmount()) {
            log.warn("Insufficient balance for account: {}", request.getAccountId());
            return new PaymentResponse(
                null,
                "FAILED",
                "Insufficient balance",
                balanceResponse.getBalance()
            );
        }

        // Step 3: Calculate new balance and update
        Double newBalance = balanceResponse.getBalance() - request.getAmount();
        accountServiceClient.updateBalance(request.getAccountId(), newBalance);
        log.info("Balance updated. New balance: {}", newBalance);

        // Step 4: Get email for notification
        EmailResponse emailResponse = accountServiceClient.getEmail(request.getAccountId());

        // Step 5: Generate transaction ID and send Kafka notification
        String transactionId = UUID.randomUUID().toString();
        notificationProducer.sendPaymentNotification(
            request.getAccountId(),
            emailResponse.getEmail(),
            request.getAmount(),
            "SUCCESS",
            transactionId
        );

        log.info("Payment processed successfully. Transaction ID: {}", transactionId);
        return new PaymentResponse(
            transactionId,
            "SUCCESS",
            "Payment processed successfully",
            newBalance
        );
    }
}

