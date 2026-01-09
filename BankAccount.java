package acount;

import java.io.Serializable;

public abstract class BankAccount implements Serializable {

    private int accountNumber;
    private String customerName;
    protected double balance;

    public BankAccount(int accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    // Getter (Encapsulation)
    public int getAccountNumber() {
        return accountNumber;
    }

    // Common methods
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited");
    }

    public double getBalance() {
        return balance;
    }

    public void displayAccountDetails() {
        System.out.println("Account No : " + accountNumber);
        System.out.println("Name       : " + customerName);
        System.out.println("Balance    : " + balance);
    }

    // Abstract methods
    public abstract void withdraw(double amount);
    public abstract void calculateInterest();
}
