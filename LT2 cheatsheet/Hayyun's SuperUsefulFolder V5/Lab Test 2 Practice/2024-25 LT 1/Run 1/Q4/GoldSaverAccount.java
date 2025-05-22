/*
 * Name    :
 * Email ID:
*/

import java.util.ArrayList;

public class GoldSaverAccount extends Account implements FeeCharger{
    private double totalFees;
    private static double goldPrice = 4000;
    private static ArrayList<GoldSaverAccount> goldSaverAccounts = new ArrayList<GoldSaverAccount>();

    // 0.01 implies 1% fee of the amount being withdrawn
    private static final double FEE_RATE = 0.01;


    // You may declare variables and write methods here
    public GoldSaverAccount(Person owner){
        super(owner);
    }

    public void addInterest();

    
    public static double getGoldPrice() {
        return goldPrice;
    }
}
