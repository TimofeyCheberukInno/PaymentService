package org.example.impl.mapper;

import org.example.impl.dto.payment.PaymentRequestDto;
import org.example.impl.dto.payment.PaymentResponseDto;
import org.example.impl.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PaymentMapper {
    Payment toEntity(PaymentRequestDto paymentRequestDto);

    PaymentResponseDto toDto(Payment payment);

    List<PaymentResponseDto> toDtoList(List<Payment> payments);
}
