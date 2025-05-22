/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class Utility1 {
    public static ArrayList<SavingsAccount> getSavingsAccountsWithAtLeast(ArrayList<Account> accounts, double minAmount){
        ArrayList<SavingsAccount> result = new ArrayList<>();
        if(accounts == null) return result;

        for(Account account : accounts){
            if(account instanceof SavingsAccount){
                if(account.getBalance() >= minAmount){
                    result.add((SavingsAccount) account);
                }
            }
        }

        return result;
    }
    // Write your code here
}
