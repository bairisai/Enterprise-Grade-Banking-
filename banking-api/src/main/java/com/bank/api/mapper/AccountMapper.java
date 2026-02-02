package com.bank.api.mapper;

import com.bank.api.dto.AccountResponse;
import com.bank.api.dto.CreateAccountRequest;
import com.bank.api.dto.PagedResponse;
import com.bank.repository.entity.Account;
import org.springframework.data.domain.Page;

import java.util.List;

public class AccountMapper {
    public static Account toEntity(CreateAccountRequest request) {
        Account account = new Account();
        account.setAccountNumber(request.getAccountNumber());
        account.setBalance(request.getInitialBalance());
        return account;
    }

    public static AccountResponse toResponse(Account account) {
        AccountResponse response = new AccountResponse();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setBalance(account.getBalance());
        response.setStatus(account.getStatus());
        return response;
    }

    public static PagedResponse<AccountResponse> toPagedResponse(Page<Account> page) {
        List<AccountResponse> responses = page.getContent().stream()
                .map(AccountMapper::toResponse).toList();
        PagedResponse<AccountResponse> response = new PagedResponse<>();
        response.setContent(responses);
        response.setPage(page.getNumber());
        response.setSize(page.getSize());
        response.setTotalPages(page.getTotalPages());
        response.setTotalElements(page.getTotalElements());
        return response;
    }
}
