package com.bank.api.controller.v1;

import com.bank.api.dto.AccountResponse;
import com.bank.api.dto.CreateAccountRequest;
import com.bank.api.dto.PagedResponse;
import com.bank.api.mapper.AccountMapper;
import com.bank.repository.entity.Account;
import com.bank.service.AccountService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }
    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        log.info("Received create account request");
        Account account = accountService.createAccount(request.getAccountNumber(), request.getInitialBalance());

        return ResponseEntity.status(HttpStatus.CREATED).body(AccountMapper.toResponse(account));
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber) {
        Account account = accountService.getByAccountNumber(accountNumber);

        AccountResponse response = new AccountResponse();

        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setBalance(account.getBalance());
        response.setStatus(account.getStatus());

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public ResponseEntity<PagedResponse<AccountResponse>> getAllAccounts(@PageableDefault(size = 10) Pageable pageable) {
        Page<Account> page = accountService.getAllAccounts(pageable);
        return ResponseEntity.ok(AccountMapper.toPagedResponse(page));
    }
}
