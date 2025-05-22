import java.util.ArrayList;

public class Account implements Comparable<Account> {
    protected Person owner;
    protected double balance;

    // 0.05 implies 5% interest rate
    protected static double interestRate = 0.05;

    protected static ArrayList<Account> accounts = new ArrayList<Account>();

    public Account(Person owner) {
        this.owner = owner;
        balance = 0;
        accounts.add(this);
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void addInterest() {
        balance += balance * interestRate;
    }

    public double getBalance() {
        return balance;
    }

    public Person getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return "[" + owner.getName() + "," + balance + "]";
    }

    public static double getInterestRate() {
        return interestRate;
    }

    public static void setInterestRate(double newInterestRate) {
        interestRate = newInterestRate;
    }

    public static ArrayList<Account> getAccounts() {
        return accounts;
    }

    public int compareTo(Account otherAccount) {
        return owner.compareTo(otherAccount.owner);
    }
}