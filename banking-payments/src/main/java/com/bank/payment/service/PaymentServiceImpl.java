package com.bank.payment.service;

import com.bank.common.enums.PaymentStatus;
import com.bank.common.enums.TransactionType;
import com.bank.payment.entity.AccountTransaction;
import com.bank.payment.entity.Payment;
import com.bank.payment.repository.AccountTransactionRepository;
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

    private final AccountTransactionRepository transactionRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository, AccountRepository accountRepository, AccountTransactionRepository transactionRepository) {
        this.paymentRepository = paymentRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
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
        // Create Payment FIRST

        Payment payment = new Payment();

        payment.setExternalReference(externalReference);

        payment.setFromAccountId(fromAccountId);

        payment.setToAccountId(toAccountId);

        payment.setAmount(amount);

        payment.setCurrency(currency);

        payment.setStatus(PaymentStatus.INITIATED);

        Payment savedPayment = paymentRepository.save(payment);


        // Debit sender
        sender.setBalance(sender.getBalance().subtract(amount));

        accountRepository.save(sender);

        log.info("Debited {} from account {}", amount, sender.getId());


        // Credit receiver
        receiver.setBalance(receiver.getBalance().add(amount));

        accountRepository.save(receiver);

        log.info("Credited {} to account {}", amount, receiver.getId());


        // Ledger Debit
        AccountTransaction debit = new AccountTransaction();

        debit.setAccountId(sender.getId());

        debit.setAmount(amount);

        debit.setType(TransactionType.DEBIT);

        debit.setPaymentId(savedPayment.getId());

        transactionRepository.save(debit);


        // Ledger Credit
        AccountTransaction credit = new AccountTransaction();

        credit.setAccountId(receiver.getId());

        credit.setAmount(amount);

        credit.setType(TransactionType.CREDIT);

        credit.setPaymentId(savedPayment.getId());

        transactionRepository.save(credit);


        // Final status
        savedPayment.setStatus(PaymentStatus.SETTLED);




        log.info("Payment created successfully. paymentId= {}, externalRef= {}", savedPayment.getId(), externalReference);
        return paymentRepository.save(savedPayment);
    }
}
