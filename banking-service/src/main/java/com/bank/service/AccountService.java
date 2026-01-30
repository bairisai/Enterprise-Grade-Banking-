package com.bank.service;

import com.bank.repository.entity.Account;

import java.math.BigDecimal;

public interface AccountService {
    Account createAccount(String accountNumber, BigDecimal balance);
    Account getByAccountNumber(String accountNumber);
}
