package acount;

public class CurrentAccount extends BankAccount {

    public CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void withdraw(double amount) {
        balance -= amount; // overdraft allowed
        System.out.println("Withdrawal Successful");
    }

    @Override
    public void calculateInterest() {
        System.out.println("No interest for Current Account");
    }
}
