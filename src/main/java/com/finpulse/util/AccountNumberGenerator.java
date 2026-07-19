package com.finpulse.util;

import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class AccountNumberGenerator {

    private static final Random RANDOM = new Random();

    public String generateAccountNumber() {
        StringBuilder sb = new StringBuilder("FP");
        for (int i = 0; i < 10; i++) {
            sb.append(RANDOM.nextInt(10));
        }
        return sb.toString();
    }
}