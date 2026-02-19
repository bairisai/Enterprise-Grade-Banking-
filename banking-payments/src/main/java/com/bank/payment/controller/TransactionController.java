package com.bank.payment.controller;

import com.bank.payment.dto.AccountTransactionResponse;
import com.bank.payment.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/{accountId}/transactions")
    public List<AccountTransactionResponse> getTransactions(
            @PathVariable Long accountId) {

        return transactionService.getTransactions(accountId);

    }

}
