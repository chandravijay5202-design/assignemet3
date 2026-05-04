package com.assignment.day3;
import java.util.Scanner;

public class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    public BankAccount(String accountNumber, String accountHolderName,
                       double balance, String accountType) {

        if (balance < 1000) {
            System.out.println("Initial balance must be at least ₹1000.");
            return;
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public boolean deposit(double amount) {
        if (amount > 0 && amount <= 50000) {
            balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= 1000) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void displayInfo() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Holder Name: " + accountHolderName);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: ₹" + balance);
    }

      public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---- Create Bank Account ----");

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        BankAccount acc = new BankAccount(accNo, name, bal, type);

        acc.displayInfo();

        System.out.print("\nEnter amount to deposit: ");
        double dep = sc.nextDouble();

        if (acc.deposit(dep)) {
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Deposit failed! Max ₹50,000 allowed.");
        }

        System.out.println("Current Balance: ₹" + acc.getBalance());

        System.out.print("\nEnter amount to withdraw: ");
        double wd = sc.nextDouble();

        if (acc.withdraw(wd)) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Withdrawal failed! Minimum ₹1000 balance required.");
        }

        System.out.println("Final Balance: ₹" + acc.getBalance());
        sc.close();
    }
}
