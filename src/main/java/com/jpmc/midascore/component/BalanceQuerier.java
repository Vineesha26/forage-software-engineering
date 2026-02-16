package com.jpmc.midascore.component;

import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Balance;
import com.jpmc.midascore.repository.UserRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BalanceQuerier {

    @Autowired
    private UserRecordRepository userRepository;

    public Balance query(Long userId) {
        return userRepository.findById(userId)
                .map(user -> new Balance((float) user.getBalance())) // cast double -> float
                .orElse(new Balance(0.0f)); // also use float literal
    }
}
