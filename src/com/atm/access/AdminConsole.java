package com.atm.access;

import com.atm.storage.Repository;
import java.util.Scanner;

public class AdminConsole {
    private final Repository data;

    public AdminConsole(Repository data) {
        this.data = data;
    }

    public void engage(Scanner sc) {
        System.out.print("Enter Technician ID: ");
        String id = sc.next();
        System.out.print("Enter PIN: ");
        String pin = sc.next();
        
        System.out.println("\nVerifying technician credentials...");
        if (data.verifyTech(id, pin)) {
            System.out.println("\u2713 Technician authentication successful!\n");
            
            boolean techSession = true;
            while (techSession) {
                System.out.println("=== TECHNICIAN MENU ===");
                System.out.println("1. Perform Maintenance");
                System.out.println("2. Add Papers");
                System.out.println("3. Logout");
                System.out.print("Select option: ");
                String choice = sc.next();
                
                switch (choice) {
                    case "1":
                        performMaintenance(sc);
                        break;
                    case "2":
                        addPapers(sc);
                        break;
                    case "3":
                        System.out.println("\nLogging out technician...");
                        techSession = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.\n");
                }
            }
            System.out.println("Returning to main menu...\n");
        } else {
            System.out.println("\u274c Access Denied. Invalid Technician ID or PIN.\n");
        }
    }
    
    private void displayATMStatus() {
        System.out.println("\n=== ATM STATUS REPORT ===");
        System.out.println("Vault Level: $" + String.format("%.2f", data.getMachineFunds()));
        System.out.println("System Status: \u2713 OK");
        System.out.println("Cash Dispenser: \u2713 Operational");
        System.out.println("Card Reader: \u2713 Operational");
        System.out.println("Network Connection: \u2713 Connected");
        System.out.println("Last Reboot: 2026-02-01 08:00 AM");
        System.out.println("Uptime: 3 days 16 hours\n");
    }
    
    private void displayMaintenanceReport() {
        System.out.println("\n=== MAINTENANCE REPORT ===");
        System.out.println("Scheduled Maintenance: None required");
        System.out.println("\nLast Maintenance:");
        System.out.println("  - Cash Refill: 2026-01-30");
        System.out.println("  - Filter Replacement: 2026-01-15");
        System.out.println("  - Software Update: 2026-01-20");
        System.out.println("\nNext Scheduled Maintenance: 2026-03-30\n");
    }
    
    private void displayPaperCount() {
        int paperCount = data.getPaperCount();
        System.out.println("\n=== PAPER COUNT REPORT ===");
        System.out.println("Remaining Receipt Paper Rolls: " + paperCount);
        if (paperCount > 200) {
            System.out.println("Status: \u2713 GOOD (Sufficient supply)");
        } else if (paperCount > 50) {
            System.out.println("Status: \u26a0 WARNING (Low supply)");
        } else {
            System.out.println("Status: \u274c CRITICAL (Urgent refill needed!)");
        }
        System.out.println("\nRecommended Action: Refill when count drops below 50\n");
    }
    
    private void performMaintenance(Scanner sc) {
        System.out.println("\n=== PERFORM MAINTENANCE ===");
        System.out.println("Performing routine ATM maintenance...");
        System.out.println("1. Check Cash Vault");
        System.out.println("2. Check Card Reader");
        System.out.println("3. Check Receipt Printer");
        System.out.println("4. Full System Check");
        System.out.println("5. Back to Menu");
        System.out.print("Select option: ");
        String choice = sc.next();
        
        switch (choice) {
            case "1":
                System.out.println("\n✓ Checking Cash Vault...");
                System.out.println("  - Vault Level: $" + String.format("%.2f", data.getMachineFunds()));
                System.out.println("  - Status: OPERATIONAL");
                System.out.println("✓ Cash Vault maintenance complete\n");
                break;
            case "2":
                System.out.println("\n✓ Checking Card Reader...");
                System.out.println("  - Card Reader Status: OPERATIONAL");
                System.out.println("  - Last cleaned: 2026-02-01");
                System.out.println("✓ Card Reader maintenance complete\n");
                break;
            case "3":
                System.out.println("\n✓ Checking Receipt Printer...");
                System.out.println("  - Printer Status: OPERATIONAL");
                System.out.println("  - Paper Count: " + data.getPaperCount());
                System.out.println("✓ Receipt Printer maintenance complete\n");
                break;
            case "4":
                System.out.println("\n✓ Performing Full System Check...");
                System.out.println("  - Cash Vault: OPERATIONAL");
                System.out.println("  - Card Reader: OPERATIONAL");
                System.out.println("  - Receipt Printer: OPERATIONAL");
                System.out.println("  - Network Connection: CONNECTED");
                System.out.println("  - System Status: ALL SYSTEMS OK");
                System.out.println("✓ Full system maintenance complete\n");
                break;
            case "5":
                break;
            default:
                System.out.println("Invalid option. Please try again.\n");
        }
    }
    
    private void addPapers(Scanner sc) {
        System.out.println("\n=== ADD PAPERS ===");
        System.out.print("Enter number of receipt paper rolls to add: ");
        
        try {
            int rolls = sc.nextInt();
            
            if (rolls > 0) {
                data.refillPaper(rolls);
                System.out.println("\n✓ Successfully added " + rolls + " receipt paper rolls");
                System.out.println("  - New total paper count: " + data.getPaperCount());
                System.out.println("  - Status: Paper supply updated\n");
            } else {
                System.out.println("\n✗ Invalid amount. Please enter a positive number.\n");
            }
        } catch (java.util.InputMismatchException e) {
            sc.nextLine(); // Clear the invalid input from scanner buffer
            System.out.println("\n✗ Error: You have entered a wrong number. Please enter a valid integer.\n");
        }
    }

    private void editATMSettings(Scanner sc) {
        System.out.println("\n=== EDIT ATM SETTINGS ===");
        System.out.println("1. Update Daily Withdrawal Limit");
        System.out.println("2. Update Transaction Fee");
        System.out.println("3. Update Maintenance Interval");
        System.out.println("4. Back to Menu");
        System.out.print("Select option: ");
        String choice = sc.next();
        
        switch (choice) {
            case "1":
                System.out.print("Enter new daily withdrawal limit: $");
                double limit = sc.nextDouble();
                data.updateWithdrawalLimit(limit);
                System.out.println("\u2713 Daily withdrawal limit updated to: $" + String.format("%.2f", limit) + "\n");
                break;
            case "2":
                System.out.print("Enter new transaction fee percentage: ");
                double fee = sc.nextDouble();
                data.updateTransactionFee(fee);
                System.out.println("\u2713 Transaction fee updated to: " + String.format("%.2f", fee) + "%\n");
                break;
            case "3":
                System.out.print("Enter new maintenance interval (in days): ");
                int interval = sc.nextInt();
                data.updateMaintenanceInterval(interval);
                System.out.println("\u2713 Maintenance interval updated to: " + interval + " days\n");
                break;
            case "4":
                break;
            default:
                System.out.println("Invalid option. Please try again.\n");
        }
    }
    
    private void makeSystemChanges(Scanner sc) {
        System.out.println("\n=== MAKE SYSTEM CHANGES ===");
        System.out.println("1. Refill Cash Vault");
        System.out.println("2. Refill Receipt Paper");
        System.out.println("3. Update System Configuration");
        System.out.println("4. Reset Daily Counters");
        System.out.println("5. Back to Menu");
        System.out.print("Select option: ");
        String choice = sc.next();
        
        switch (choice) {
            case "1":
                System.out.print("Enter amount to add to vault: $");
                double amount = sc.nextDouble();
                data.refillCashVault(amount);
                System.out.println("\u2713 Cash vault refilled by: $" + String.format("%.2f", amount) + "\n");
                break;
            case "2":
                System.out.print("Enter number of paper rolls to add: ");
                int rolls = sc.nextInt();
                data.refillPaper(rolls);
                System.out.println("\u2713 Receipt paper refilled with " + rolls + " rolls\n");
                break;
            case "3":
                System.out.println("Updating system configuration...");
                data.updateSystemConfig();
                System.out.println("\u2713 System configuration updated successfully\n");
                break;
            case "4":
                data.resetDailyCounters();
                System.out.println("\u2713 Daily counters have been reset\n");
                break;
            case "5":
                break;
            default:
                System.out.println("Invalid option. Please try again.\n");
        }
    }
}
