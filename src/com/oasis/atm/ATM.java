package com.oasis.atm;

import java.util.List;
import java.util.Scanner;

/**
 * Console user interface: handles login and the ATM menu.
 */
public class ATM {
    private static final int MAX_ATTEMPTS = 3;
    private final Bank bank;
    private final Scanner scanner;
    private Account currentAccount;

    public ATM(Bank bank, Scanner scanner) {
        this.bank = bank;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("=========================================");
        System.out.println("     Welcome to " + bank.getName() + " ATM");
        System.out.println("=========================================");
        if (login()) {
            showMenu();
        } else {
            System.out.println("Too many failed attempts. Your card has been blocked.");
        }
        System.out.println("Thank you for using " + bank.getName() + " ATM. Goodbye!");
    }

    /** Allows up to 3 attempts; returns true on success. */
    private boolean login() {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("\nEnter User ID: ");
            String userId = readLine();
            System.out.print("Enter PIN: ");
            String pin = readLine();

            currentAccount = bank.authenticate(userId, pin);
            if (currentAccount != null) {
                System.out.println("\nLogin successful! Welcome, " + currentAccount.getHolderName() + ".");
                return true;
            }
            int left = MAX_ATTEMPTS - attempt;
            System.out.println("Invalid User ID or PIN." +
                    (left > 0 ? " Attempts remaining: " + left : ""));
        }
        return false;
    }

    private void showMenu() {
        while (true) {
            System.out.println("\n------------- ATM MENU -------------");
            System.out.printf("A/C: %s | Balance: Rs.%,.2f%n",
                    currentAccount.getAccountNumber(), currentAccount.getBalance());
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose an option (1-5): ");

            switch (readLine()) {
                case "1": showHistory(); break;
                case "2": withdraw(); break;
                case "3": deposit(); break;
                case "4": transfer(); break;
                case "5": return;
                default: System.out.println("Invalid choice. Please enter 1 to 5.");
            }
        }
    }

    private void showHistory() {
        List<Transaction> list = currentAccount.getTransactions();
        System.out.println("\n--------- TRANSACTION HISTORY ---------");
        if (list.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : list) System.out.println(t);
    }

    private void withdraw() {
        double amount = readAmount("Enter amount to withdraw: Rs.");
        if (amount < 0) return;
        try {
            currentAccount.withdraw(amount, "WITHDRAW", "Cash withdrawal");
            System.out.printf("Please collect your cash. New balance: Rs.%,.2f%n",
                    currentAccount.getBalance());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
    }

    private void deposit() {
        double amount = readAmount("Enter amount to deposit: Rs.");
        if (amount < 0) return;
        try {
            currentAccount.deposit(amount, "DEPOSIT", "Cash deposit");
            System.out.printf("Deposit successful. New balance: Rs.%,.2f%n",
                    currentAccount.getBalance());
        } catch (IllegalArgumentException e) {
            System.out.println("Deposit failed: " + e.getMessage());
        }
    }

    private void transfer() {
        System.out.print("Enter recipient account number: ");
        String to = readLine();
        double amount = readAmount("Enter amount to transfer: Rs.");
        if (amount < 0) return;
        try {
            bank.transfer(currentAccount, to, amount);
            System.out.printf("Transfer successful. New balance: Rs.%,.2f%n",
                    currentAccount.getBalance());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }
    }

    /**
     * Reads a positive amount. Returns -1 when input is not a valid
     * positive number, after printing an error message.
     */
    private double readAmount(String prompt) {
        System.out.print(prompt);
        String input = readLine();
        try {
            double amount = Double.parseDouble(input);
            if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
                System.out.println("Invalid amount. Please enter a number greater than zero.");
                return -1;
            }
            return Math.round(amount * 100) / 100.0; // keep 2 decimal places
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numbers only.");
            return -1;
        }
    }

    /** Safe line read; exits cleanly if input ends unexpectedly. */
    private String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println("\nInput closed. Exiting.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }
}
