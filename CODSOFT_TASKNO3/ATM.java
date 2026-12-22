package TASKNO3;

import java.util.Scanner;

public class ATM {

    private final BankAccount account;
    private final Scanner sc;

    public ATM(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please select 1 to 4.");
            }
        }
        sc.close();
    }

    private void checkBalance() {
        System.out.printf("Current Balance: Rs. %.2f%n", account.getBalance());
    }

    private void handleDeposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = readDouble();

        if (account.deposit(amount)) {
            System.out.printf("Deposited Rs. %.2f successfully.%n", amount);
            checkBalance();
        } else {
            System.out.println("Deposit failed. Amount must be greater than zero.");
        }
    }

    private void handleWithdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = readDouble();

        if (account.withdraw(amount)) {
            System.out.printf("Please collect your cash: Rs. %.2f%n", amount);
            checkBalance();
        } else if (amount <= 0) {
            System.out.println("Withdrawal failed. Amount must be greater than zero.");
        } else {
            System.out.println("Transaction declined: Insufficient balance.");
        }
    }

    private int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private double readDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid amount. Enter a valid number: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
