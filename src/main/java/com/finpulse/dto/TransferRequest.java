package com.finpulse.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class TransferRequest {
    @NotBlank(message = "Recipient account number is required")
    @Size(min = 10, max = 20, message = "Account number must be 10-20 characters")
    private String recipientAccount;

    @NotBlank(message = "Recipient name is required")
    private String recipientName;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "1.00", message = "Minimum transfer amount is ₹1")
    @DecimalMax(value = "500000.00", message = "Maximum transfer amount is ₹5,00,000")
    private BigDecimal amount;

    @Size(max = 255, message = "Description must not exceed 255 characters")
    private String description;
}