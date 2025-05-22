
import java.util.*;

public class Utility1 {
    public static ArrayList<SavingsAccount> getSavingsAccountsWithAtLeast(ArrayList<Account> accounts, double minAmount) {
        ArrayList<SavingsAccount> result = new ArrayList<>();

        if (accounts == null) {
            return result;
        }

        for (Account obj : accounts) {
            if (obj instanceof SavingsAccount acc && acc.getBalance() >= minAmount) {
                result.add(acc);
            }
        }
        return result;
    }
}
