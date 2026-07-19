package com.finpulse.util;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Component
public class TransactionIdGenerator {

    private static final Random RANDOM = new Random();

    public String generateTransactionId() {
        LocalDateTime now = LocalDateTime.now();
        String datePart = now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        int randomPart = 1000 + RANDOM.nextInt(9000);
        return "TXN" + datePart + randomPart;
    }
}