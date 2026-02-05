package com.bank.payment.service;

import com.bank.payment.entity.Payment;

import java.math.BigDecimal;
import java.util.UUID;

public interface PaymentService {
    Payment createPayment(
            UUID externalReference,
            Long fromAccountId,
            Long toAccountId,
            BigDecimal amount,
            String currency
    );
}
