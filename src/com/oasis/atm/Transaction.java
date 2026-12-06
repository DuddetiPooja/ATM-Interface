package com.oasis.atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single transaction (withdraw, deposit, transfer).
 * Objects are immutable: once created, a transaction never changes.
 */
public class Transaction {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private final String type;
    private final double amount;
    private final LocalDateTime dateTime;
    private final String details;
    private final double balanceAfter;

    public Transaction(String type, double amount, String details, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.details = details;
        this.balanceAfter = balanceAfter;
        this.dateTime = LocalDateTime.now(); // record the exact time of the transaction
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getDetails() { return details; }
    public double getBalanceAfter() { return balanceAfter; }

    @Override
    public String toString() {
        return String.format("%-20s | %-14s | Rs.%,12.2f | Bal: Rs.%,12.2f | %s",
                dateTime.format(FORMAT), type, amount, balanceAfter, details);
    }
}
