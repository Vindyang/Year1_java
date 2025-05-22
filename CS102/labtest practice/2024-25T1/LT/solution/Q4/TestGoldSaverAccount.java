// DO NOT EDIT

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class TestGoldSaverAccount {
    private static void checkGoldSaverAccount() {
        System.out.println("=== Check GoldSaverAccount ===");

        Person p = new Person("Amy");
        GoldSaverAccount gsa = new GoldSaverAccount(p);
        gsa.deposit(6000);

        boolean isAccount = gsa instanceof Account;
        System.out.printf("Is an Account? %s\n", isAccount);

        boolean isFeeCharger = (gsa instanceof FeeCharger);
        System.out.printf("Is a FeeCharger? %s\n", isFeeCharger);

        // + withdraw(): boolean
        String withdrawResult;
        try {
            Method mtd = GoldSaverAccount.class.getDeclaredMethod("withdraw", Double.TYPE);

            
            if (!Modifier.isPublic(mtd.getModifiers())) {
                withdrawResult = "Modifier is wrong.";
            } else if (mtd.getParameterCount() != 1) {
                withdrawResult = "Parameter count is wrong'.";
            } else if (mtd.getReturnType() != Boolean.TYPE) {
                withdrawResult = "Does not return boolean'.";
            } else {
                final boolean expected = true;
                boolean actual = gsa.withdraw(400);

                if (expected == actual) {
                    withdrawResult = "true";
                } else {
                    withdrawResult = "Output mismatch; Expected:\""
                        + expected + "\" Actual:\"" + actual + "\"";

                }
            }

        } catch (NoSuchMethodException e) {
            withdrawResult = "No withdraw() method";
        }
        System.out.printf("Check '+ withdraw(): String' ? %s\n", withdrawResult);
        System.out.println();
    }

    public static void testWithdraw1() {
        System.out.println("=== Check testWithdraw1() ===");
        Person p = new Person("Amy");
        GoldSaverAccount gsa = new GoldSaverAccount(p);
        gsa.deposit(6000);
        boolean result = gsa.withdraw(5000);
        System.out.println("Expected returned value: true");
        System.out.println("Actual returned value:   " + result);

        // Original balance = 6000
        // Withdraw         = 5000
        // Fee = 1% of 5000 =   50
        // New balance      =  950
        System.out.println("Expected balance: 950.0");
        System.out.println("Actual balance:   " + gsa.getBalance());
        System.out.println();
    }

    public static void testWithdraw2() {
        System.out.println("=== Check testWithdraw2() ===");
        Person p = new Person("Amy");
        GoldSaverAccount gsa = new GoldSaverAccount(p);
        gsa.deposit(6000);
        boolean result = gsa.withdraw(6000);
        System.out.println("Expected returned value: false");
        System.out.println("Actual returned value:   " + result);

        // Original balance = 6000
        // Withdraw         = 6000
        // Fee = 1% of 5000 =   60
        // New balance      = 6000 (withdraw should fail)
        System.out.println("Expected balance: 6000.0");
        System.out.println("Actual balance:   " + gsa.getBalance());
        System.out.println();
    }

    public static void testGetTotalFees() {
        System.out.println("=== Check testGetTotalFees() ===");
        Person p = new Person("Amy");
        GoldSaverAccount gsa = new GoldSaverAccount(p);
        gsa.deposit(6000);
        gsa.withdraw(1000);  // fee = 10
        gsa.withdraw(8000);  // fee = 0 (since withdraw should fail)
        gsa.withdraw(2000);  // fee = 20
        System.out.println("Expected result: 30.0");
        System.out.println("Actual result:   " + gsa.getTotalFees());
        System.out.println();
    }

    public static void testAddInterest() {
        System.out.println("=== Check testAddInterest() ===");
        Person p = new Person("Amy");
        GoldSaverAccount gsa = new GoldSaverAccount(p);
        gsa.deposit(6000);
        gsa.addInterest();
        System.out.println("Expected balance: 6000.0");
        System.out.println("Actual balance:   " + gsa.getBalance());
        System.out.println();
    }

    public static void testSetGoldPrice() {
        System.out.println("=== Check testSetGoldPrice() ===");

        Person p1 = new Person("Amy");
        GoldSaverAccount gsa1 = new GoldSaverAccount(p1);
        gsa1.deposit(6000);

        Person p2 = new Person("Ben");
        GoldSaverAccount gsa2 = new GoldSaverAccount(p2);
        gsa2.deposit(2000);

        // Increase gold price by 2%
        GoldSaverAccount.setGoldPrice(4080);

        // All gold saver accounts should increase balance by 2%
        System.out.println("Expected balance: 6120.0");
        System.out.println("Actual balance:   " + gsa1.getBalance());
        System.out.println("Expected balance: 2040.0");
        System.out.println("Actual balance:   " + gsa2.getBalance());
        System.out.println();
    }

    public static void main(String[] args) {
        try {
            checkGoldSaverAccount();
        } catch (Throwable t) {
            t.printStackTrace();
        }

        try {
            testWithdraw1();
        } catch (Throwable t) {
            t.printStackTrace();
        }

        try {
            testGetTotalFees();
        } catch (Throwable t) {
            t.printStackTrace();
        }

        try {
            testWithdraw2();
        } catch (Throwable t) {
            t.printStackTrace();
        }

        try {
            testAddInterest();
        } catch (Throwable t) {
            t.printStackTrace();
        }

        try {
            testSetGoldPrice();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}