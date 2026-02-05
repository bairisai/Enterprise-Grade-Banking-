package com.bank.payment.dto;

import com.bank.common.enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class PaymentResponse {
    private Long paymentId;
    private UUID externalReference;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
}
