/*
 * Name    :
 * Email ID:
*/

import java.sql.Savepoint;
import java.util.ArrayList;

public class Utility2 {
    public static ArrayList<Person> getPersonsWithSavingsButNoCheque(ArrayList<Account> accounts){
        ArrayList<Person> result = new ArrayList<>();
        ArrayList<Person> hasChequeAccount = new ArrayList<>();
        ArrayList<Person> noChequeAccount = new ArrayList<>();

        if(accounts == null)return result;

        for(Account account : accounts){
            if(account instanceof ChequeAccount){
                if(!hasChequeAccount.contains(account.getOwner()))hasChequeAccount.add(account.getOwner());
            }

            if(account instanceof SavingsAccount && !(account instanceof ChequeAccount)){
                if(!noChequeAccount.contains(account.getOwner()))noChequeAccount.add(account.getOwner());
            }
        }

        for(Person person : noChequeAccount){
            if(!hasChequeAccount.contains(person)){
                result.add(person);
            }
        }

        return result;
    }
    // Write your code here
}
