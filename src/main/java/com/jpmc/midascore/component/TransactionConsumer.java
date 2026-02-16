package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.UserRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TransactionConsumer {

    @Autowired
    private UserRecordRepository userRepository;

    public void consume(Transaction transaction) {
        UserRecord sender = userRepository.findByName(transaction.getSenderId())
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        UserRecord recipient = userRepository.findByName(transaction.getRecipientId())
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        // You can now inspect balances
        System.out.println("Sender balance: " + sender.getBalance());
        System.out.println("Recipient balance: " + recipient.getBalance());

        // Optionally, update balances here
        sender.setBalance(sender.getBalance() - transaction.getAmount());
        recipient.setBalance(recipient.getBalance() + transaction.getAmount());
        userRepository.save(sender);
        userRepository.save(recipient);
    }
}
