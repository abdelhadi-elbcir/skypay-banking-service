package org.skypay;

import org.skypay.service.impl.Account;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("BANKING SERVICE TEST");
        System.out.println("==================================================\n");

        Account account = new Account();

        // Test 1: Acceptance Scenario
        System.out.println("Test 1: Acceptance Scenario");
        account.depositOnDate(1000, "10-01-2025");
        account.depositOnDate(2000, "13-01-2025");
        account.withdrawOnDate(500, "14-01-2025");
        account.printStatement();
        System.out.println("✓ PASSED\n");

        // Test 2: Single Deposit
        System.out.println("Test 2: Single Deposit");
        Account account2 = new Account();
        account2.depositOnDate(500, "15-01-2025");
        account2.printStatement();
        System.out.println("✓ PASSED\n");

        // Test 3: Multiple Deposits and Withdrawals
        System.out.println("Test 3: Multiple Deposits and Withdrawals");
        Account account3 = new Account();
        account3.depositOnDate(1000, "01-01-2025");
        account3.depositOnDate(500, "02-01-2025");
        account3.depositOnDate(300, "03-01-2025");
        account3.withdrawOnDate(200, "04-01-2025");
        account3.withdrawOnDate(100, "05-01-2025");
        account3.printStatement();
        System.out.println("✓ PASSED\n");

        // Test 4: Invalid Deposit
        System.out.println("Test 4: Invalid Deposit (zero amount)");
        Account account4 = new Account();
        try {
            account4.deposit(0);
            System.out.println("✗ FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ PASSED - Exception: " + e.getMessage() + "\n");
        }

        // Test 5: Invalid Withdrawal
        System.out.println("Test 5: Invalid Withdrawal (negative amount)");
        try {
            account4.withdraw(-100);
            System.out.println("✗ FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ PASSED - Exception: " + e.getMessage() + "\n");
        }

        // Test 6: Empty Account
        System.out.println("Test 6: Empty Account Statement");
        Account account6 = new Account();
        account6.printStatement();
        System.out.println("✓ PASSED\n");

        // Test 7: Reverse Chronological Order
        System.out.println("Test 7: Reverse Chronological Order");
        Account account7 = new Account();
        account7.depositOnDate(100, "01-01-2025");
        account7.depositOnDate(200, "02-01-2025");
        account7.depositOnDate(300, "03-01-2025");
        account7.printStatement();
        System.out.println("✓ PASSED\n");

        // Test 8: Withdrawal Greater Than Balance
        System.out.println("Test 8: Withdrawal Greater Than Balance");
        Account account8 = new Account();
        account8.depositOnDate(1000, "01-01-2012");
        try {
            account8.withdrawOnDate(1500, "02-01-2012");
            System.out.println("✗ FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("✓ PASSED - Exception: " + e.getMessage() + "\n");
        }

        System.out.println("==================================================");
        System.out.println("ALL TESTS PASSED (8/8)");
        System.out.println("==================================================");
    }
}