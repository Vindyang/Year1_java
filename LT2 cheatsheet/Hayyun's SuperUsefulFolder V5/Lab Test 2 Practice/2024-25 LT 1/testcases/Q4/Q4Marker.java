import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class Q4Marker {

    private static int totalMark = 0;
    private static PrintStream writer;

    public static void main(String[] args) 
    throws IOException {

        testA1();
        testA2();
        testA3();
        testA4();
        testA5();

        testB1();
        testB2();
        testB3();

        // Write total mark for this question
        String outputFilename = "../q4mark.txt";
        boolean append = false;
        writer = new PrintStream(new FileOutputStream(outputFilename, append));
        System.out.println(totalMark);
        writer.println(totalMark);
        writer.close();
    }

    // Test withdraw when there is enough money in the account.
    // A 1% fee of withdrawn amount should be charged.
    public static void testA1() {
        try {
            Person p = new Person("Betty");
            GoldSaverAccount gsa = new GoldSaverAccount(p);
            gsa.deposit(300);
            boolean result = gsa.withdraw(200);
    
            // Original balance = 300
            // Withdraw         = 200
            // Fee = 1% of 200  =   2
            // New balance      =  98
            boolean correctResult = true;
            double correctBalance = 98;

            int mark = 0;
            if (result == correctResult && gsa.getBalance() == correctBalance) {
                mark = 1;
            } else {
                System.out.println("testA1 failed: " + result + "," + gsa.getBalance());
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA1 failed:");
            e.printStackTrace();
        }
    }

    // Test withdraw when there is not enough money in the account.
    // The account balance should remain unchanged
    public static void testA2() {
        try {
            Person p = new Person("Betty");
            GoldSaverAccount gsa = new GoldSaverAccount(p);
            gsa.deposit(300);
            boolean result = gsa.withdraw(298);
    
            // Original balance = 300
            // Withdraw         = 298
            // Fee = 1% of 298  =   2.98
            // New balance      = 200 (since 298 + 2.98 > 300)
            boolean correctResult = false;
            double correctBalance = 300;

            int mark = 0;
            if (result == correctResult && gsa.getBalance() == correctBalance) {
                mark = 1;
            } else {
                System.out.println("testA2 failed: " + result + "," + gsa.getBalance());
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA2 failed:");
            e.printStackTrace();
        }
    }

    // Test withdraw when there is not enough money in the account.
    // The account balance should remain unchanged.
    // Also test to make sure that GoldSaverAccount implements interface FeeCharger.
    public static void testA3() {
        try {
            Person p = new Person("Betty");
            GoldSaverAccount gsa = new GoldSaverAccount(p);
            gsa.deposit(10000);
            gsa.withdraw(2000);  // fee = 20
            gsa.withdraw(8000);  // fee = 0 (since withdraw should fail)
            gsa.withdraw(3000);  // fee = 30
            gsa.withdraw(4999);  // fee = 0 (since withdraw should fail)
            gsa.withdraw(1000);  // fee = 10
            FeeCharger fc = gsa;
    
            // Total fee = 20 + 30 + 10 = 60
            double correctResult = 60;
            double actualResult = fc.getTotalFees();

            int mark = 0;
            if (actualResult == correctResult) {
                mark = 1;
            } else {
                System.out.println("testA3 failed: " + actualResult);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA3 failed:");
            e.printStackTrace();
        }
    }

    // Test to make sure addInterest() does not actually add interest.
    // The account balance should remain unchanged.
    // Also test to make sure that GoldSaverAccount extends superclass Account.
    public static void testA4() {
        try {
            Person p = new Person("Betty");
            Account a = new GoldSaverAccount(p);
            a.deposit(12000);
            a.addInterest();
    
            // Balance shold remain unchanged
            double correctResult = 12000;
            double actualResult = a.getBalance();

            int mark = 0;
            if (actualResult == correctResult) {
                mark = 1;
            } else {
                System.out.println("testA4 failed: " + actualResult);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA4 failed:");
            e.printStackTrace();
        }
    }

    // Test to make sure that setGoldPrice() correctly
    // affects the balances of all accounts.
    public static void testA5() {
        try {

            Person p1 = new Person("Adam");
            GoldSaverAccount gsa1 = new GoldSaverAccount(p1);
            gsa1.deposit(12000);
    
            Person p2 = new Person("Betty");
            GoldSaverAccount gsa2 = new GoldSaverAccount(p2);
            gsa2.deposit(1000);
    
            // Decrease gold price by 3%
            double pct = 1 - 0.03;
            GoldSaverAccount.setGoldPrice(GoldSaverAccount.getGoldPrice() * pct);
    
            // All gold saver accounts should decrease balance by 3%
            double correctResult1 = 12000 * pct;
            double correctResult2 = 1000 * pct;
            double actualResult1 = gsa1.getBalance();
            double actualResult2 = gsa2.getBalance();

            int mark = 0;
            if (actualResult1 == correctResult1 && actualResult2 == correctResult2) {
                mark = 1;
            } else {
                System.out.println("testA5 failed: " + actualResult1 + "," + actualResult2);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testA5 failed:");
            e.printStackTrace();
        }
    }

    public static void testB1() {
        try {
            ArrayList<Account> accounts = new ArrayList<Account>();

            Account a1 = new SavingsAccount(new Person("Adam"));
            Account a2 = new ChequeAccount(new Person("Betty"));
            Account a3 = new Account(new Person("Charlie"));
            Account a4 = new SavingsAccount(new Person("Diana"));
            Account a5 = new SavingsAccount(new Person("Ed"));
            Account a6 = new SavingsAccount(new Person("Felicia"));

            a1.deposit(200);
            a2.deposit(200);
            a3.deposit(200);
            a4.deposit( 80);
            a5.deposit(110);
            a6.deposit( 90);

            accounts.add(a1);
            accounts.add(a2);
            accounts.add(a3);
            accounts.add(a4);
            accounts.add(a5);
            accounts.add(a6);

            double minAmount = 100;
            ArrayList<SavingsAccount> list = Utility1.getSavingsAccountsWithAtLeast(accounts, minAmount);

            // Sort in ascending order
            Collections.sort(list);

            String actualResult = list.toString();
            String correctResult = "[[Adam,200.0], [Ed,110.0]]";

            int mark = 0;
            if (actualResult.equals(correctResult)) {
                mark = 2;
            } else {
                System.out.println("testB1 failed: " + actualResult);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB1 failed:");
            e.printStackTrace();
        }
    }

    public static void testB2() {
        try {
            // We need this to ensure ID of first person created in
            // this test is 1, in case some tests previously did not
            // successfully run
            Person.resetCount();

            ArrayList<Account> accounts = new ArrayList<Account>();

            Person p1 = new Person("Adam");
            Person p2 = new Person("Betty");
            Person p3 = new Person("Charlie");
            Person p4 = new Person("Diana");
            Person p5 = new Person("Ed");
            Person p6 = new Person("Felicia");
            Person p7 = new Person("Greg");
            Person p8 = new Person("Helen");

            // This is another person who is also named "Betty",
            // but it's a different Betty referred to by p2.
            // Therefore the Betty referred to by p2 has a SavingsAccount
            // but does NOT have a ChequeAccount (see below).
            Person p9 = new Person("Betty"); 

            Account a1 = new Account(p1);
            Account a2 = new SavingsAccount(p2);
            Account a3 = new ChequeAccount(p3);
            Account a4 = new Account(p4);
            Account a5 = new SavingsAccount(p4);
            Account a6 = new Account(p5);
            Account a7 = new ChequeAccount(p5);
            Account a8 = new SavingsAccount(p6);
            Account a9 = new ChequeAccount(p6);
            Account a10 = new Account(p7);
            Account a11 = new SavingsAccount(p7);
            Account a12 = new ChequeAccount(p7);
            Account a13 = new SavingsAccount(p8);
            Account a14 = new SavingsAccount(p8);
            Account a15 = new ChequeAccount(p9);

            a1.deposit(200);
            a2.deposit(100);
            a3.deposit(500);
            a4.deposit( 10);
            a5.deposit( 20);
            a6.deposit(300);
            a7.deposit(500);
            a8.deposit(300);
            a9.deposit(700);
            a10.deposit( 70);
            a11.deposit( 30);
            a12.deposit(800);
            a13.deposit(200);
            a14.deposit( 10);
            a15.deposit(300);

            accounts.add(a1);
            accounts.add(a2);
            accounts.add(a3);
            accounts.add(a4);
            accounts.add(a5);
            accounts.add(a6);
            accounts.add(a7);
            accounts.add(a8);
            accounts.add(a9);
            accounts.add(a10);
            accounts.add(a11);
            accounts.add(a12);
            accounts.add(a13);
            accounts.add(a14);
            accounts.add(a15);

            ArrayList<Person> list = Utility2.getPersonsWithSavingsButNoCheque(accounts);

            // Sort in ascending order
            Collections.sort(list);

            String actualResult = list.toString();
            String correctResult = "[[2,Betty], [4,Diana], [8,Helen]]";

            int mark = 0;
            if (actualResult.equals(correctResult)) {
                mark = 2;
            } else {
                System.out.println("testB2 failed: " + actualResult);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB2 failed:");
            e.printStackTrace();
        }
    }

    public static void testB3() {
        try {
            // We need this to ensure ID of first person created in
            // this test is 1, in case some tests previously did not
            // successfully run
            Person.resetCount();

            ArrayList<Account> accounts = new ArrayList<Account>();

            Person p1 = new Person("Adam");
            Person p2 = new Person("Betty");
            Person p3 = new Person("Charlie");
            Person p4 = new Person("Diana");
            Person p5 = new Person("Ed");
            Person p6 = new Person("Felicia");
            Person p7 = new Person("Greg");
            Person p8 = new Person("Helen");

            // This is another person who is also named "Betty",
            // but it's a different Betty referred to by p2.
            // Therefore neither Betty has more than $400 (see below).
            Person p9 = new Person("Betty"); 

            Account a1 = new Account(p1);
            Account a2 = new SavingsAccount(p2);
            Account a3 = new ChequeAccount(p3);
            Account a4 = new Account(p4);
            Account a5 = new SavingsAccount(p4);
            Account a6 = new Account(p5);
            Account a7 = new ChequeAccount(p5);
            Account a8 = new SavingsAccount(p6);
            Account a9 = new ChequeAccount(p6);
            Account a10 = new Account(p7);
            Account a11 = new SavingsAccount(p7);
            Account a12 = new ChequeAccount(p7);
            Account a13 = new SavingsAccount(p8);
            Account a14 = new SavingsAccount(p8);
            Account a15 = new ChequeAccount(p9);

            a1.deposit(200);
            a2.deposit(250);
            a3.deposit(500);
            a4.deposit( 10);
            a5.deposit( 20);
            a6.deposit(200);
            a7.deposit(150);
            a8.deposit(200);
            a9.deposit(200);
            a10.deposit( 70);
            a11.deposit(140);
            a12.deposit(200);
            a13.deposit(200);
            a14.deposit( 10);
            a15.deposit(250);

            accounts.add(a1);
            accounts.add(a2);
            accounts.add(a3);
            accounts.add(a4);
            accounts.add(a5);
            accounts.add(a6);
            accounts.add(a7);
            accounts.add(a8);
            accounts.add(a9);
            accounts.add(a10);
            accounts.add(a11);
            accounts.add(a12);
            accounts.add(a13);
            accounts.add(a14);
            accounts.add(a15);

            int minAmount = 400;
            ArrayList<Person> list = Utility3.getPersonsWithAtLeast(accounts, minAmount);

            // Sort in ascending order
            Collections.sort(list);
            
            String actualResult = list.toString();
            String correctResult = "[[3,Charlie], [6,Felicia], [7,Greg]]";

            int mark = 0;
            if (actualResult.equals(correctResult)) {
                mark = 2;
            } else {
                System.out.println("testB3 failed: " + actualResult);
            }
            totalMark += mark;
        } catch (Exception e) {
            System.out.println("testB3 failed:");
            e.printStackTrace();
        }
    }

}
