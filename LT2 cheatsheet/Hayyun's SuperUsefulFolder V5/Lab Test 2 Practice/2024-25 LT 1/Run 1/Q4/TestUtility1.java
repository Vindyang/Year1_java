// DO NOT EDIT

import java.util.ArrayList;

public class TestUtility1 {
    public static void main(String[] args) {
        System.out.println("=== Test Utility1.getSavingsAccountsWithAtLeast() ===");

        try {
            test1();
        } catch (Throwable t) {
            t.printStackTrace();
        }

        try {
            test2();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    public static void test1() {
        System.out.println("test1(): null");
        ArrayList<Account> accounts = null;
        double minAmount = 1000;
        ArrayList<SavingsAccount> result = Utility1.getSavingsAccountsWithAtLeast(accounts, minAmount);
        boolean empty = result.isEmpty();
        System.out.println("Expected: true");
        System.out.println("Actual:   " + empty);
        System.out.println();
    }

    public static void test2() {
        System.out.println("test2(): simple case");
        ArrayList<Account> accounts = new ArrayList<Account>();

        Account a1 = new Account(new Person("Amy"));
        Account a2 = new SavingsAccount(new Person("Ben"));
        Account a3 = new SavingsAccount(new Person("Cindy"));
        Account a4 = new SavingsAccount(new Person("Dan"));
        Account a5 = new ChequeAccount(new Person("Evelyn"));

        a1.deposit(2000);
        a2.deposit(2000);
        a3.deposit( 500);
        a4.deposit(1000);
        a5.deposit(2000);

        accounts.add(a1);
        accounts.add(a2);
        accounts.add(a3);
        accounts.add(a4);
        accounts.add(a5);

        double minAmount = 1000;
        ArrayList<SavingsAccount> result = Utility1.getSavingsAccountsWithAtLeast(accounts, minAmount);
        System.out.println("Expected: [[Ben,2000.0], [Dan,1000.0]]");
        System.out.println("Actual:   " + result.toString());
        System.out.println();
    }
}