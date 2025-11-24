package org.example.impl.dto.payment;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.impl.domain.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentRequestDto(
        @NotNull(message = "Payment orderId should not be null")
        @Positive(message = "Order id should be positive")
        Long orderId,

        @NotNull(message = "Payment userId should not be null")
        @Positive(message = "User id should be positive")
        Long userId,

        @NotNull(message = "Payment status should not be null")
        PaymentStatus status,

        @NotNull(message = "Payment timestamp should not be null")
        LocalDateTime timestamp,

        @NotNull(message = "Payment amount should not be null")
        @DecimalMin(value = "0.01", message = "Payment amount should be at least 0.01")
        BigDecimal amount
) { }
