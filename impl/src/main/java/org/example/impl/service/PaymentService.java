package org.example.impl.service;

import org.example.impl.client.RandomOrgClient;
import org.example.impl.domain.PaymentStatus;
import org.example.impl.dto.payment.PaymentRequestDto;
import org.example.impl.dto.payment.PaymentResponseDto;
import org.example.impl.entity.Payment;
import org.example.impl.mapper.PaymentMapper;
import org.example.impl.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;
    private final RandomOrgClient randomOrgClient;

    @Autowired
    public PaymentService(
            PaymentRepository paymentRepository,
            PaymentMapper paymentMapper,
            RandomOrgClient client
    ) {
        this.paymentRepository = paymentRepository;
        this.paymentMapper = paymentMapper;
        this.randomOrgClient = client;
    }

    @Transactional
    public PaymentResponseDto createPayment(PaymentRequestDto paymentRequestDto) {
        PaymentStatus status;
        if(randomOrgClient.getRandomNumber() % 2 == 0) {
            status = PaymentStatus.COMPLETED;
        }
        else{
            status = PaymentStatus.FAILED;
        }

        Payment payment = paymentMapper.toEntity(paymentRequestDto);
        payment.setStatus(status);
        Payment savedPayment = paymentRepository.save(payment);

        return paymentMapper.toDto(savedPayment);
    }

    @Transactional
    public PaymentResponseDto updatePayment(PaymentRequestDto paymentRequestDto) {
        Payment payment = paymentMapper.toEntity(paymentRequestDto);
        paymentRepository.save(payment);
        return paymentMapper.toDto(payment);
    }

    @Transactional
    public void deletePayment(String id) {
        paymentRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public PaymentResponseDto getPaymentById(String id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Payment with id %s not found", id)));
        return paymentMapper.toDto(payment);
    }

    @Transactional(readOnly = true)
    public PaymentResponseDto getPaymentByOrderId(Long orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Payment with order id %d not found", orderId)));
        return paymentMapper.toDto(payment);
    }

    @Transactional(readOnly = true)
    public PaymentResponseDto getPaymentByUserId(Long userId) {
        Payment payment = paymentRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException(String.format("Payment with user id %d not found", userId)));
        return paymentMapper.toDto(payment);
    }

    @Transactional(readOnly = true)
    public List<PaymentResponseDto> getPaymentsByStatuses(List<PaymentStatus> statuses) {
        List<Payment> payments = paymentRepository.findByStatusIn(statuses);
        return paymentMapper.toDtoList(payments);
    }

    @Transactional(readOnly = true)
    public BigDecimal getPaymentsTotalAmountOfPaymentsForDatePeriod(LocalDateTime from, LocalDateTime to) {
        return paymentRepository.findTotalAmountOfPaymentsForDatePeriod(from, to);
    }
}
