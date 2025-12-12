# Skypay Banking Service - Complete Implementation Guide

## Project Overview

This project implements a **core banking system** for Skypay technical test, providing essential banking functionalities including deposits, withdrawals, and account statement generation with full validation and error handling.

---

## What Was Built

### 1. Core Banking Service (`Account.java`)

A complete implementation of the `AccountService` interface with the following capabilities:

#### **Required Public Interface**
```java
public interface AccountService {
    void deposit(int amount);      // Add funds to account
    void withdraw(int amount);     // Remove funds from account
    void printStatement();         // Display transaction history
}
```

#### **Key Features**
- **Transaction Management**: Stores all deposits and withdrawals with dates
- **Balance Tracking**: Maintains cumulative balance for each transaction
- **Statement Printing**: Displays transactions in reverse chronological order
- **Input Validation**: Validates all amounts and account state
- **Error Handling**: Throws meaningful exceptions for invalid operations

#### **Testing Support Methods**
- `depositOnDate(int amount, String dateString)` - Create deposits on specific dates
- `withdrawOnDate(int amount, String dateString)` - Create withdrawals on specific dates

---

## Implementation Details

### Architecture

```
Account Class
├── ArrayList<Transaction> transactions
│   └── Stores all account activity
├── Public Methods
│   ├── deposit(int)
│   ├── withdraw(int)
│   ├── printStatement()
│   ├── depositOnDate(int, String)
│   └── withdrawOnDate(int, String)
└── Inner Class: Transaction
    ├── LocalDate date
    ├── int amount
    └── boolean isDeposit
```

### Data Structure

**Transaction Storage:**
- Uses `ArrayList<Transaction>` (as specified in requirements)
- Each transaction is immutable and timestamped
- No external repositories or databases

**Balance Calculation:**
- Cumulative balance from first transaction onwards
- Running balance displayed for each transaction in statement
- Reflects account state at each point in time

### Date Handling

| Aspect | Format | Example |
|--------|--------|---------|
| Storage | `LocalDate` objects | 2012-01-10 |
| Display Output | dd/MM/yyyy | 10/01/2012 |
| Test Input | dd-MM-yyyy | 10-01-2012 |

### Validation & Error Handling

**Amount Validation:**
```
✓ Must be greater than zero
✗ Zero or negative amounts rejected
→ Throws: IllegalArgumentException("Amount must be greater than zero")
```

**Balance Validation:**
```
✓ Withdrawal amount cannot exceed current balance
✗ Overdraft attempts prevented
→ Throws: IllegalArgumentException with current balance and requested amount
```

---

## Test Suite (8 Comprehensive Tests)

All tests are implemented in `Main.java` and demonstrate proper banking operations:

### **Test 1: Acceptance Scenario**
- **What**: The exact example from Skypay specifications
- **Transactions**:
    - Deposit 1000 on 10-01-2012
    - Deposit 2000 on 13-01-2012
    - Withdrawal 500 on 14-01-2012
- **Expected Output**:
  ```
  Date || Amount || Balance
  14/01/2012 || -500 || 2500
  13/01/2012 || 2000 || 3000
  10/01/2012 || 1000 || 1000
  ```
- **Status**: ✓ PASSED

### **Test 2: Single Deposit**
- **What**: Basic deposit functionality
- **Scenario**: Single deposit of 500
- **Verification**: Correct balance calculation
- **Status**: ✓ PASSED

### **Test 3: Multiple Deposits and Withdrawals**
- **What**: Complex transaction sequence
- **Scenario**:
    - 3 deposits (1000, 500, 300)
    - 2 withdrawals (200, 100)
    - Final balance: 1500
- **Verification**: Accurate balance tracking across multiple operations
- **Status**: ✓ PASSED

### **Test 4: Invalid Deposit (Zero Amount)**
- **What**: Exception handling for invalid input
- **Scenario**: Attempt to deposit 0
- **Expected**: IllegalArgumentException thrown
- **Message**: "Amount must be greater than zero"
- **Status**: ✓ PASSED

### **Test 5: Invalid Withdrawal (Negative Amount)**
- **What**: Exception handling for negative values
- **Scenario**: Attempt to withdraw -100
- **Expected**: IllegalArgumentException thrown
- **Status**: ✓ PASSED

### **Test 6: Empty Account Statement**
- **What**: Edge case handling
- **Scenario**: Print statement with no transactions
- **Expected**: Header row only, graceful handling
- **Status**: ✓ PASSED

### **Test 7: Reverse Chronological Order**
- **What**: Transaction ordering verification
- **Scenario**: 3 deposits on different dates
- **Expected**: Newest transaction appears first
- **Verification**: Proper chronological ordering
- **Status**: ✓ PASSED

### **Test 8: Withdrawal Greater Than Balance** 
- **What**: Insufficient balance prevention
- **Scenario**:
    - Account balance: 1000
    - Attempt withdrawal: 1500
- **Expected**: IllegalArgumentException thrown
- **Message**: "Insufficient balance. Current balance: 1000, Requested withdrawal: 1500"
- **Benefit**: Prevents overdraft operations
- **Status**: ✓ PASSED

---

## Expected Test Output

```
==================================================
BANKING SERVICE TEST
==================================================

Test 1: Acceptance Scenario
Date || Amount || Balance
14/01/2012 || -500 || 2500
13/01/2012 || 2000 || 3000
10/01/2012 || 1000 || 1000
✓ PASSED

Test 2: Single Deposit
Date || Amount || Balance
15/01/2012 || 500 || 500
✓ PASSED

Test 3: Multiple Deposits and Withdrawals
Date || Amount || Balance
05/01/2012 || -100 || 1500
04/01/2012 || -200 || 1600
03/01/2012 || 300 || 1800
02/01/2012 || 500 || 1500
01/01/2012 || 1000 || 1000
✓ PASSED

Test 4: Invalid Deposit (zero amount)
✓ PASSED - Exception: Amount must be greater than zero

Test 5: Invalid Withdrawal (negative amount)
✓ PASSED - Exception: Amount must be greater than zero

Test 6: Empty Account Statement
Date || Amount || Balance
✓ PASSED

Test 7: Reverse Chronological Order
Date || Amount || Balance
03/01/2012 || 300 || 600
02/01/2012 || 200 || 300
01/01/2012 || 100 || 100
✓ PASSED

Test 8: Withdrawal Greater Than Balance
✓ PASSED - Exception: Insufficient balance. Current balance: 1000, Requested withdrawal: 1500

==================================================
ALL TESTS PASSED (8/8)
==================================================
```

---

## Summary

This is a **simple, banking service implementation** that:

✓ Meets all Skypay technical test requirements  
✓ Implements proper error handling and validation  
✓ Includes 8 comprehensive test cases  
✓ Provides clear, maintainable code

**All tests pass.**

---

## Contact 

For questions about this implementation abdelhadielbcir@gmail.com