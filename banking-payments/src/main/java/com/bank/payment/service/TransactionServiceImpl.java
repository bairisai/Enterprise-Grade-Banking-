package com.bank.payment.service;

import com.bank.payment.dto.AccountTransactionResponse;
import com.bank.payment.entity.AccountTransaction;
import com.bank.payment.repository.AccountTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService{

    private final AccountTransactionRepository accountTransactionRepository;
    @Override
    public List<AccountTransactionResponse> getTransactions(Long accountId) {
        List<AccountTransaction> transactions =
                accountTransactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId);

        return transactions.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private AccountTransactionResponse mapToResponse(AccountTransaction txn) {

        AccountTransactionResponse response = new AccountTransactionResponse();

        response.setTransactionId(txn.getId());
        response.setAmount(txn.getAmount());
        response.setType(txn.getType());
        response.setPaymentId(txn.getPaymentId());
        response.setCreatedAt(txn.getCreatedAt());

        return response;
    }

}
