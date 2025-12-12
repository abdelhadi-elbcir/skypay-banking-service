package org.skypay.model;

import java.time.LocalDate;

public class Transaction {

    private LocalDate date;
    private int amount;
    private boolean isDeposit;

    public Transaction(LocalDate date, int amount, boolean isDeposit) {
        this.date = date;
        this.amount = amount;
        this.isDeposit = isDeposit;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getAmount() {
        return amount;
    }

    public boolean isDeposit() {
        return isDeposit;
    }

}
