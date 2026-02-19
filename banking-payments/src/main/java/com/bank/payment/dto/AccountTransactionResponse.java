package com.bank.payment.dto;

import com.bank.common.enums.TransactionType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AccountTransactionResponse {

    private Long transactionId;

    private TransactionType type;

    private BigDecimal amount;

    private Long paymentId;

    private LocalDateTime createdAt;

}
