package com.plurasight;

import com.sun.source.tree.CatchTree;

import java.awt.*;
import java.security.PublicKey;
import java.util.Scanner;

// Home screen
public class Ledger {
    public static void main(String[] args) {
        System.out.println("D. Add A Deposit");
        System.out.println("P. Make A Payment");
        System.out.println("L. Display Ledger Screen");
        System.out.println("X. Exit");

        System.out.println("Make a Selection");
        Scanner myscanner = new Scanner(System.in);
        String choice;

        // Get user input
        Scanner myScanner = new Scanner(System.in);
        choice = myScanner.nextLine();

        // Make it case insensitive
        switch (choice.toUpperCase()) {
            case "D":
                System.out.println("Adding a deposit...");
                break;
            case "P":
                System.out.println("Showing payments...");
                break;
            case "L":
                System.out.println("Opening reports menu...");
                break;
            case "X":
                System.out.println("Exiting App...");
                break;
            default:
                System.out.println("Invalid selection. Please try again.");

        }
    }

    // Ledger App
    public static void LedgerMenu () {

    boolean isRunning = true;
    while (isRunning) {

        // Entries options
        System.out.println("""
                Select from multiple entries display for vendor)
                (A) Display entries
                (D) Display deposits
                (P) Display payments
                (R) Display reports
                (H) Back to home menu""");

        char ledgerMenu = Character.toUpperCase(true);

        switch (ledgerMenu) {
            case 'A':
                displayEntries("openLedger");
                break;
            case 'D':
                displayEntries("deposit");
                break;
            case 'P':
                displayEntries("payment");
                break;
            case 'R':
                displayEntries("Reports");
                break;
            case 'H':
                displayEntrires("Return to Home Screen...");
                isRunning = false;
                break;
            default:
                System.out.println("Invalid selection. Please try again.");


        }
    }
}

    private static void displayEntrires(String s) {

        }

    // Simulated method for displaying entries
    public static void displayEntries(String type) {
        System.out.println("Displaying: " + type);
        // In a real app, you'd read from a file or database here
    }

    // Placeholder for reports submenu
    public static void displayReportsMenu(Scanner input) {
        System.out.println("\n--- Reports Menu ---");
        System.out.println("1) Month To Date");
        System.out.println("2) Previous Month");
        System.out.println("3) Year To Date");
        System.out.println("4) Previous Year");
        System.out.println("5) Search by Vendor");
        System.out.println("0) Back to Ledger Menu");
        System.out.print("Select an option: ");

        String reportChoice = input.nextLine().trim();

        switch (reportChoice) {
            case "1":
                System.out.println("Running Month To Date Report...");
                break;
            case "2":
                System.out.println("Running Previous Month Report...");
                break;
            case "3":
                System.out.println("Running Year To Date Report...");
                break;
            case "4":
                System.out.println("Running Previous Year Report...");
                break;
            case "5":
                System.out.print("Enter vendor name: ");
                String vendor = input.nextLine();
                System.out.println("Searching for vendor: " + vendor);
                break;
            case "0":
                System.out.println("Returning to Ledger Menu...");
                break;
            default:
                System.out.println("Invalid report selection.");
        }
    }
}

