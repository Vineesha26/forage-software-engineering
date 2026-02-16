package com.jpmc.midascore;

import com.jpmc.midascore.component.TransactionConsumer;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.UserRecordRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext
@EmbeddedKafka(partitions = 1, brokerProperties = {"listeners=PLAINTEXT://localhost:9093", "port=9093"})
public class TaskFourTests {

    @Autowired
    private EmbeddedKafkaBroker embeddedKafkaBroker;

    @Autowired
    private UserPopulator userPopulator;

    @Autowired
    private TransactionConsumer transactionConsumer;

    @Autowired
    private UserRecordRepository userRepository;

    @BeforeEach
    void setUp() {
        // Point Spring Kafka to embedded broker
        System.setProperty("spring.kafka.bootstrap-servers", embeddedKafkaBroker.getBrokersAsString());

        // Populate test users using setters
        UserRecord alice = new UserRecord();
        alice.setName("alice");       // use setter
        alice.setBalance(5000.0);     // use setter
        userRepository.save(alice);

        UserRecord wilbur = new UserRecord();
        wilbur.setName("wilbur");     // use setter
        wilbur.setBalance(3376.0);    // use setter
        userRepository.save(wilbur);
    }


    @Test
    void testTransactionWithIncentive() {
        // Fetch sender and recipient before transaction
        UserRecord aliceBefore = userRepository.findByName("alice").orElseThrow();
        UserRecord wilburBefore = userRepository.findByName("wilbur").orElseThrow();

        double aliceBalanceBefore = aliceBefore.getBalance();
        double wilburBalanceBefore = wilburBefore.getBalance();

        // Create transaction
        Transaction tx = new Transaction();
        tx.setSenderId("alice");
        tx.setRecipientId("wilbur");
        tx.setAmount(100.0);

        // Consume transaction (updates balances)
        transactionConsumer.consume(tx);

        // Fetch recipient again
        UserRecord wilburAfter = userRepository.findByName("wilbur").orElseThrow();
        System.out.println("Wilbur balance after transaction: " + wilburAfter.getBalance());

        // Check that Wilbur's balance increased by at least transaction amount
        assertEquals(wilburBalanceBefore + 100.0, wilburAfter.getBalance());
    }
}
