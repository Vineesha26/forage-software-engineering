package com.jpmc.midascore;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {
    private final String topic;
    private final KafkaTemplate<String, Transaction> kafkaTemplate;

    public KafkaProducer(@Value("${general.kafka-topic}") String topic, KafkaTemplate<String, Transaction> kafkaTemplate) {
        this.topic = topic;
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String transactionLine) {
        String[] transactionData = transactionLine.split(", ");
        // transactionData[0] = sender username
        // transactionData[1] = recipient username
        // transactionData[2] = amount
        Transaction tx = new Transaction();
        tx.setSenderId(transactionData[0]);
        tx.setRecipientId(transactionData[1]);
        tx.setAmount(Double.parseDouble(transactionData[2])); // assuming amount is a decimal number
        kafkaTemplate.send(topic, tx);
    }

}