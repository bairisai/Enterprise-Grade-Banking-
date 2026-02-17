package com.bank.payment.service;

import com.bank.common.enums.PaymentStatus;
import com.bank.payment.entity.Payment;
import com.bank.payment.repository.PaymentRepository;
import com.bank.repository.entity.Account;
import com.bank.repository.repository.AccountRepository;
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

    private final AccountRepository accountRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository, AccountRepository accountRepository) {
        this.paymentRepository = paymentRepository;
        this.accountRepository = accountRepository;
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

        Account sender = accountRepository.findById(fromAccountId)
                .orElseThrow(() -> new IllegalStateException("Sender account not found"));

        Account receiver = accountRepository.findById(toAccountId)
                .orElseThrow(() -> new IllegalStateException("Receiver account not found"));

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient Balance");
        }
        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));
        accountRepository.save(sender);
        accountRepository.save(receiver);
        //Create new payment
        Payment payment = new Payment();
        payment.setExternalReference(externalReference);
        payment.setFromAccountId(fromAccountId);
        payment.setToAccountId(toAccountId);
        payment.setAmount(amount);
        payment.setCurrency(currency);
        payment.setStatus(PaymentStatus.SETTLED);

        Payment savedPayment = paymentRepository.save(payment);
        log.info("Payment created successfully. paymentId= {}, externalRef= {}", savedPayment.getId(), externalReference);
        return savedPayment;
    }
}
