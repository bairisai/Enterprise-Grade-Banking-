package com.bank.payment.service;

import com.bank.payment.dto.AccountTransactionResponse;

import java.util.List;

public interface TransactionService {

    List<AccountTransactionResponse> getTransactions(Long accountId);

}
