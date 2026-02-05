package com.bank.common.enums;

public enum PaymentStatus {
    INITIATED(false),
    VALIDATED(false),
    AUTHORIZED(false),
    SETTLED(true),
    FAILED(true),
    REVERSED(true);
    private final boolean terminal;

    PaymentStatus(boolean terminal) {
        this.terminal = terminal;
    }

    public boolean isTerminal() {
        return terminal;
    }
}
