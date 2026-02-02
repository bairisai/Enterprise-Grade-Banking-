package com.bank.service;

import com.bank.common.enums.AccountStatus;
import com.bank.repository.entity.Account;
import com.bank.repository.repository.AccountRepository;
import com.bank.service.exception.AccountAlreadyExistsException;
import com.bank.service.exception.AccountNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Service

public class AccountServiceImpl implements AccountService{

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    @Transactional
    public Account createAccount(String accountNumber, BigDecimal balance) {
        if (accountRepository.findByAccountNumber(accountNumber).isPresent()) {
            throw new AccountAlreadyExistsException("Account already exists");
        }
        log.info("Creating account with accountNumber={}",accountNumber);
        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setBalance(balance);
        account.setStatus(AccountStatus.ACTIVE);
        Account savedAccount = accountRepository.save(account);
        log.info("Account Successfully created with id={}",savedAccount.getId());
        return savedAccount;
    }

    @Override
    @Transactional(readOnly = true)
    public Account getByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Account> getAllAccounts(Pageable pageable) {
        log.info("Fetching Accounts page={}, size={}",pageable.getPageNumber(), pageable.getPageSize());
        return accountRepository.findAll(pageable);
    }
}
