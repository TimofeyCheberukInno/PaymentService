package org.example.impl.repository;

import org.example.impl.domain.PaymentStatus;
import org.example.impl.entity.Payment;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

public interface PaymentRepository extends MongoRepository<Payment, String> {
    Optional<Payment> findByOrderId(String orderId);
    Optional<Payment> findByUserId(String userId);
    List<Payment> findByStatusIn(List<PaymentStatus> statuses);
    @Aggregation(pipeline = {
            "{ $match: { timestamp: { $gte: ?0, $lte: ?1 } } }",
            "{ $group: { _id: null, total: { $sum: '$payment_amount' } } }"
    })
    BigDecimal findTotalAmountOfPaymentsForDatePeriod(LocalDateTime from, LocalDateTime to);
}