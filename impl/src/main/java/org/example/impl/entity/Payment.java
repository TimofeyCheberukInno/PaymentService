package org.example.impl.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.example.impl.domain.PaymentStatus;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "payments")
@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Payment {
    @Id
    @EqualsAndHashCode.Include
    private String id;

    @Field("order_id")
    private String orderId;

    @Field("user_id")
    private String userId;

    @Field(targetType = FieldType.STRING)
    private PaymentStatus status = PaymentStatus.PENDING;

    @CreatedDate
    private LocalDateTime timestamp;

    @Field(value = "payment_amount")
    private BigDecimal amount;
}
