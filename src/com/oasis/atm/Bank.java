package com.oasis.atm;

import java.util.ArrayList;
import java.util.List;

/**
 * Stores all accounts (in memory, using an ArrayList) and provides
 * lookup, login and transfer operations.
 */
public class Bank {
    private final String name;
    private final List<Account> accounts = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
        loadSampleAccounts();
    }

    public String getName() { return name; }

    /** Sample accounts for testing. */
    private void loadSampleAccounts() {
        accounts.add(new Account("1001001", "user1", "1234", "Pooja Sharma", 50000));
        accounts.add(new Account("1001002", "user2", "2345", "Rahul Verma", 25000));
        accounts.add(new Account("1001003", "user3", "3456", "Anita Rao", 10000));
    }

    public Account findByUserId(String userId) {
        for (Account a : accounts) {
            if (a.getUserId().equalsIgnoreCase(userId)) return a;
        }
        return null;
    }

    public Account findByAccountNumber(String accountNumber) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accountNumber)) return a;
        }
        return null;
    }

    /** Returns the account if User ID and PIN match, otherwise null. */
    public Account authenticate(String userId, String pin) {
        Account a = findByUserId(userId);
        return (a != null && a.validatePin(pin)) ? a : null;
    }

    /**
     * Moves money between two accounts. Withdraw happens first: if it fails
     * (e.g. low balance) an exception is thrown and nothing is deposited.
     */
    public void transfer(Account from, String toAccountNumber, double amount) {
        Account to = findByAccountNumber(toAccountNumber);
        if (to == null) {
            throw new IllegalArgumentException("Recipient account not found.");
        }
        if (to == from) {
            throw new IllegalArgumentException("Cannot transfer to your own account.");
        }
        from.withdraw(amount, "TRANSFER OUT", "To A/C " + to.getAccountNumber()
                + " (" + to.getHolderName() + ")");
        to.deposit(amount, "TRANSFER IN", "From A/C " + from.getAccountNumber()
                + " (" + from.getHolderName() + ")");
    }
}
