package org.skypay.service.impl;

import org.skypay.model.Transaction;
import org.skypay.service.fascade.AccountService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Account implements AccountService {

    protected ArrayList<Transaction> transactions;
    protected static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Account() {
        this.transactions = new ArrayList<>();
    }

    @Override
    public void deposit(int amount) {
        validateAmount(amount);
        transactions.add(new Transaction(LocalDate.now(), amount, true));
    }

    @Override
    public void withdraw(int amount) {
        validateAmount(amount);
        validateSufficientBalance(amount);
        transactions.add(new Transaction(LocalDate.now(), amount, false));
    }

    public void depositOnDate(int amount, String dateString) {
        validateAmount(amount);
        LocalDate date = parseDate(dateString);
        transactions.add(new Transaction(date, amount, true));
    }

    public void withdrawOnDate(int amount, String dateString) {
        validateAmount(amount);
        validateSufficientBalance(amount);
        LocalDate date = parseDate(dateString);
        transactions.add(new Transaction(date, amount, false));
    }

    @Override
    public void printStatement() {
        System.out.println("Date || Amount || Balance");

        // First, calculate running balances
        ArrayList<Integer> balances = new ArrayList<>();
        int balance = 0;
        for (Transaction transaction : transactions) {
            if (transaction.isDeposit()) {
                balance += transaction.getAmount();
            } else {
                balance -= transaction.getAmount();
            }
            balances.add(balance);
        }

        // Print in reverse chronological order (newest first)
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction transaction = transactions.get(i);
            int amount = transaction.getAmount();
            boolean isDeposit = transaction.isDeposit();
            int runningBalance = balances.get(i);

            String formattedDate = transaction.getDate().format(DATE_FORMAT);
            int displayAmount = isDeposit ? amount : -amount;

            System.out.println(formattedDate + " || " + displayAmount + " || " + runningBalance);
        }
    }

    protected void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }

    protected LocalDate parseDate(String dateString) {
        String[] parts = dateString.split("-");
        return LocalDate.of(Integer.parseInt(parts[2]), Integer.parseInt(parts[1]), Integer.parseInt(parts[0]));
    }

    protected void validateSufficientBalance(int amount) {
        int currentBalance = calculateCurrentBalance();
        if (amount > currentBalance) {
            throw new IllegalArgumentException("Insufficient balance. Current balance: " + currentBalance + ", Requested withdrawal: " + amount);
        }
    }

    protected int calculateCurrentBalance() {
        int balance = 0;
        for (Transaction transaction : transactions) {
            if (transaction.isDeposit()) {
                balance += transaction.getAmount();
            } else {
                balance -= transaction.getAmount();
            }
        }
        return balance;
    }

}
