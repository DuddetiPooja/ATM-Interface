package com.oasis.atm;

import java.util.Scanner;

/**
 * Entry point of the ATM Interface application.
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Bank bank = new Bank("Oasis Bank");
            new ATM(bank, scanner).start();
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
