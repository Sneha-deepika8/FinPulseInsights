package com.finpulse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FinPulseInsightsApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinPulseInsightsApplication.class, args);
        System.out.println("========================================");
        System.out.println("  FinPulseInsights is running!");
        System.out.println("  http://localhost:8085");
        System.out.println("========================================");
    }
}