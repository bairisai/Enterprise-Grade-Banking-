package com.bank.api.dto;


import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateAccountRequest {
    private String accountNumber;
    private BigDecimal initialBalance;
}
