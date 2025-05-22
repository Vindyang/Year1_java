/*
 * Name    :
 * Email ID:
*/

import java.util.ArrayList;

public class GoldSaverAccount extends Account implements FeeCharger {
    private static double goldPrice = 4000;
    private static ArrayList<GoldSaverAccount> goldSaverAccounts = new ArrayList<GoldSaverAccount>();
    // 0.01 implies 1% fee of the amount being withdrawn
    private static final double FEE_RATE = 0.01;

    private double totalFees;

    // You may declare variables and write methods here
    public GoldSaverAccount(Person owner) {
        super(owner);
        goldSaverAccounts.add(this);
    }

    public void addInterest() {
        // no interest
    }
    
    public boolean withdraw(double amount) {
        double feesCharged = amount * FEE_RATE;

        boolean isSuccessful = super.withdraw(amount + feesCharged);
        if (isSuccessful) {
            totalFees += feesCharged;
        }
        return isSuccessful;
    }

    public static double getGoldPrice() {
        return goldPrice;
    }

    public static void setGoldPrice(double newGoldPrice) {
        double percent = (newGoldPrice - goldPrice)/goldPrice;
        goldPrice = newGoldPrice;

        for (GoldSaverAccount acc : goldSaverAccounts) {
            acc.deposit(acc.getBalance() * percent);
        }
    }

    public double getTotalFees() {
        return totalFees;
    }
}
