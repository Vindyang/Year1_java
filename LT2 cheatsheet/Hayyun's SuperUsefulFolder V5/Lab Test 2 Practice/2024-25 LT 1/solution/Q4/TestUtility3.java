// DO NOT EDIT

import java.util.ArrayList;

public class TestUtility3 {
    public static void main(String[] args) {
        System.out.println("=== Test Utility3.getPersonsWithAtLeast() ===");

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
        int minAmount = 1000;
        ArrayList<Person> result = Utility3.getPersonsWithAtLeast(accounts, minAmount);
        boolean empty = result.isEmpty();
        System.out.println("Expected: true");
        System.out.println("Actual:   " + empty);
        System.out.println();
    }

    public static void test2() {
        System.out.println("test2(): simple case");
        ArrayList<Account> accounts = new ArrayList<Account>();

        Person p1 = new Person("Amy");
        Person p2 = new Person("Ben");
        Person p3 = new Person("Cindy");
        Person p4 = new Person("Dan");

        Account a1 = new Account(p1);
        Account a2 = new SavingsAccount(p1);
        Account a3 = new SavingsAccount(p2);
        Account a4 = new SavingsAccount(p2);
        Account a5 = new SavingsAccount(p3);
        Account a6 = new ChequeAccount(p3);
        Account a7 = new ChequeAccount(p4);

        a1.deposit( 700);
        a2.deposit( 300);
        a3.deposit(1000);
        a4.deposit( 100);
        a5.deposit( 200);
        a6.deposit( 700);
        a7.deposit( 500);

        accounts.add(a1);
        accounts.add(a2);
        accounts.add(a3);
        accounts.add(a4);
        accounts.add(a5);
        accounts.add(a6);
        accounts.add(a7);

        int minAmount = 1000;
        ArrayList<Person> result = Utility3.getPersonsWithAtLeast(accounts, minAmount);
        System.out.println("Expected: [[1,Amy], [2,Ben]]");
        System.out.println("Actual:   " + result.toString());
        System.out.println();
    }
}