// DO NOT EDIT

import java.util.ArrayList;

public class TestUtility2 {
    public static void main(String[] args) {
        System.out.println("=== Test Utility2.getPersonsWithSavingsButNoCheque() ===");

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
        ArrayList<Person> result = Utility2.getPersonsWithSavingsButNoCheque(accounts);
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

        // This is another person who is also named "Cindy",
        // but it's a different Cindy referred to by p3.
        // Therefore the Cindy referred to by p3 has a SavingsAccount
        // but does NOT have a ChequeAccount (see below).
        Person p5 = new Person("Cindy"); 

        Account a1 = new Account(p1);
        Account a2 = new SavingsAccount(p1);
        Account a3 = new SavingsAccount(p2);
        Account a4 = new ChequeAccount(p1);
        Account a5 = new SavingsAccount(p3);
        Account a6 = new ChequeAccount(p4);
        Account a7 = new ChequeAccount(p5);

        a1.deposit(2000);
        a2.deposit(2000);
        a3.deposit( 500);
        a4.deposit(1000);
        a5.deposit(2000);
        a6.deposit(3000);
        a7.deposit(2000);

        accounts.add(a1);
        accounts.add(a2);
        accounts.add(a3);
        accounts.add(a4);
        accounts.add(a5);
        accounts.add(a6);
        accounts.add(a7);

        ArrayList<Person> result = Utility2.getPersonsWithSavingsButNoCheque(accounts);
        System.out.println("Expected: [[2,Ben], [3,Cindy]]");
        System.out.println("Actual:   " + result.toString());
        System.out.println();
    }
}