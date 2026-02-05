package com.bank.payment.service;

import com.bank.common.enums.PaymentStatus;
import com.bank.payment.entity.Payment;
import com.bank.payment.repository.PaymentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService{
    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    @Transactional
    public Payment createPayment(UUID externalReference, Long fromAccountId, Long toAccountId, BigDecimal amount, String currency) {
        log.info("Create payment request received. externalRef= {}",externalReference);

        //Idempotency check
        Optional<Payment> existingPayment = paymentRepository.findByExternalReference(externalReference);

        if (existingPayment.isPresent()) {
            log.warn("Duplicate payment request detected. Returning existing payment. externalRef = {}", externalReference);
            return existingPayment.get();
        }
        //Create new payment
        Payment payment = new Payment();
        payment.setExternalReference(externalReference);
        payment.setFromAccountId(fromAccountId);
        payment.setToAccountId(toAccountId);
        payment.setAmount(amount);
        payment.setCurrency(currency);
        payment.setStatus(PaymentStatus.INITIATED);

        Payment savedPayment = paymentRepository.save(payment);
        log.info("Payment created successfully. paymentId= {}, externalRef= {}", savedPayment.getId(), externalReference);
        return savedPayment;
    }
}
