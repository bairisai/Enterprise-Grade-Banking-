package com.bank.service;

import com.bank.repository.entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface AccountService {
    Account createAccount(String accountNumber, BigDecimal balance);
    Account getByAccountNumber(String accountNumber);
    Page<Account> getAllAccounts(Pageable pageable);
}
