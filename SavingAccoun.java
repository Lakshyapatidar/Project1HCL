package acount;

public class SavingAccoun extends BankAccount {

    public SavingAccoun(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.04;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }
}

