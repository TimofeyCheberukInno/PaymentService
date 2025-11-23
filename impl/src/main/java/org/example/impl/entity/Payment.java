package org.example.impl.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.example.impl.domain.PaymentStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "payments")
@Data
@EqualsAndHashCode
public class Payment {
    @Id
    private String id;

    @Field("order_id")
    private String orderId;

    @Field("user_id")
    private String userId;


    private PaymentStatus status;

    private LocalDateTime timestamp;

    @Field("payment_amount")
    private BigDecimal amount;
}
