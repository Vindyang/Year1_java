/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class Utility1 {
    public static ArrayList<SavingsAccount> getSavingsAccountsWithAtLeast(ArrayList<Account> accounts, double minAmount){
        ArrayList<SavingsAccount> result  = new ArrayList<>();
        if(accounts == null) return result;


        for(Account account : accounts){
            if(account instanceof SavingsAccount){
                SavingsAccount sa = (SavingsAccount)account;
                if(account.getBalance() >= minAmount) result.add(sa);
            }
        }

        return result;
    }
    // Write your code here
}
