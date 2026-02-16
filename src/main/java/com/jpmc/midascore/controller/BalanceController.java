package com.jpmc.midascore.controller;

import com.jpmc.midascore.entity.Balance;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.UserRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/balance")
public class BalanceController {

    @Autowired
    private UserRecordRepository userRepository;

    @GetMapping
    public Balance getBalance(@RequestParam String userId) {
        return userRepository.findByName(userId)
                .map(user -> new Balance(user.getBalance()))
                .orElse(new Balance(0));
    }
}
