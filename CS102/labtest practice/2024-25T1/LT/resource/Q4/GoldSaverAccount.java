/*
 * Name    :
 * Email ID:
*/

import java.util.ArrayList;

public class GoldSaverAccount {
    
    private static double goldPrice = 4000;
    private static ArrayList<GoldSaverAccount> goldSaverAccounts = new ArrayList<GoldSaverAccount>();

    // 0.01 implies 1% fee of the amount being withdrawn
    private static final double FEE_RATE = 0.01;


    // You may declare variables and write methods here

    
    public static double getGoldPrice() {
        return goldPrice;
    }
}
