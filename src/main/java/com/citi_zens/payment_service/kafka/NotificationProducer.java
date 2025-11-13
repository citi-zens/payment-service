package com.citi_zens.payment_service.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.citi_zens.payment_service.dto.PaymentNotification;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class NotificationProducer {

    private static final Logger log = LoggerFactory.getLogger(NotificationProducer.class);

    private static final String TOPIC = "payment-notifications";
    
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public NotificationProducer(KafkaTemplate<String, String> kafkaTemplate, 
                               ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendPaymentNotification(String accountId, String email, Double amount, 
                                       String status, String transactionId) {
        PaymentNotification notification = new PaymentNotification(
            accountId,
            email,
            amount,
            status,
            transactionId,
            System.currentTimeMillis()
        );
        
        try {
            String jsonMessage = objectMapper.writeValueAsString(notification);
            log.info("Sending JSON notification to Kafka topic '{}': {}", TOPIC, jsonMessage);
            kafkaTemplate.send(TOPIC, accountId, jsonMessage);
            log.info("Notification sent successfully");
        } catch (JsonProcessingException e) {
            log.error("Error serializing notification to JSON", e);
        }
    }
}

