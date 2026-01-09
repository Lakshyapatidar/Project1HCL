package acount;

import java.io.*;
import java.util.*;

public class BankApp {

    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static final String FILE = "bankdata.dat";

    public static void main(String[] args) {

        loadData();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Balance Enquiry");
            System.out.println("5.Display Account");
            System.out.println("6.Calculate Interest");
            System.out.println("7.Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> createAccount(sc);
                case 2 -> deposit(sc);
                case 3 -> withdraw(sc);
                case 4 -> balance(sc);
                case 5 -> display(sc);
                case 6 -> interest(sc);
                case 7 -> {
                    saveData();
                    System.out.println("Data Saved. Exit.");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void createAccount(Scanner sc) {
        System.out.print("Account No: ");
        int no = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Balance: ");
        double bal = sc.nextDouble();

        System.out.print("1.Savings  2.Current: ");
        int t = sc.nextInt();

        BankAccount acc = (t == 1)
                ? new SavingAccoun(no, name, bal)
                : new CurrentAccount(no, name, bal);

        accounts.add(acc);
        System.out.println("Account Created");
    }

    static BankAccount find(int no) {
        for (BankAccount a : accounts)
            if (a.getAccountNumber() == no)
                return a;
        return null;
    }

    static void deposit(Scanner sc) {
        System.out.print("Account No: ");
        BankAccount a = find(sc.nextInt());
        if (a != null) {
            System.out.print("Amount: ");
            a.deposit(sc.nextDouble());
        }
    }

    static void withdraw(Scanner sc) {
        System.out.print("Account No: ");
        BankAccount a = find(sc.nextInt());
        if (a != null) {
            System.out.print("Amount: ");
            a.withdraw(sc.nextDouble());
        }
    }

    static void balance(Scanner sc) {
        System.out.print("Account No: ");
        BankAccount a = find(sc.nextInt());
        if (a != null)
            System.out.println("Balance: " + a.getBalance());
    }

    static void display(Scanner sc) {
        System.out.print("Account No: ");
        BankAccount a = find(sc.nextInt());
        if (a != null)
            a.displayAccountDetails();
    }

    static void interest(Scanner sc) {
        System.out.print("Account No: ");
        BankAccount a = find(sc.nextInt());
        if (a != null)
            a.calculateInterest();
    }

    static void saveData() {
        try (ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream(FILE))) {
            o.writeObject(accounts);
        } catch (Exception e) {
            System.out.println("Save Error");
        }
    }

    static void loadData() {
        try (ObjectInputStream o = new ObjectInputStream(new FileInputStream(FILE))) {
            accounts = (ArrayList<BankAccount>) o.readObject();
        } catch (Exception e) {
            accounts = new ArrayList<>();
        }
    }
}
