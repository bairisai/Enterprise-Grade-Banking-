package com.bank.payment.entity;

import com.bank.common.entity.BaseEntity;
import com.bank.common.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "payments",
        uniqueConstraints = {
        @UniqueConstraint(name = "uk_payment_external_ref", columnNames = "external_reference")
        })
@Getter
@Setter
public class Payment extends BaseEntity {
    @Column(name = "external_reference", nullable = false, updatable = false)
    private UUID externalReference;
    @Column(nullable = false)
    private Long fromAccountId;
    @Column(nullable = false)
    private Long toAccountId;
    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;
    @Column(nullable = false, length = 3)
    private String currency;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

}
