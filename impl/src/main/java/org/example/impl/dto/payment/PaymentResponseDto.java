package org.example.impl.dto.payment;

import org.example.impl.domain.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponseDto(
        String id,
        String orderId,
        String userId,
        PaymentStatus status,
        LocalDateTime timestamp,
        BigDecimal amount
) { }