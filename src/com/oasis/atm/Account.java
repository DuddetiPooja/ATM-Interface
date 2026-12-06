package com.oasis.atm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Holds account data. All fields are private (encapsulation);
 * the balance can only change through deposit() and withdraw().
 */
public class Account {
    private final String accountNumber;
    private final String userId;
    private final String pin;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String userId, String pin,
                   String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.userId = userId;
        this.pin = pin;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getUserId() { return userId; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    /** Checks the PIN without ever exposing it through a getter. */
    public boolean validatePin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    /** Adds money. Throws if the amount is not positive. */
    public void deposit(double amount, String type, String details) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        balance += amount;
        transactions.add(new Transaction(type, amount, details, balance));
    }

    /** Removes money. Throws if the amount is invalid or the balance is too low. */
    public void withdraw(double amount, String type, String details) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance. Available: Rs." +
                    String.format("%,.2f", balance));
        }
        balance -= amount;
        transactions.add(new Transaction(type, amount, details, balance));
    }

    /** Read-only view so outside code cannot alter the history. */
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }
}
