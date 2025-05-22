/*
 * Name    :
 * Email ID:
*/

import java.sql.Savepoint;
import java.util.ArrayList;
import java.util.*;

public class Utility2 {
    public static ArrayList<Person> getPersonsWithSavingsButNoCheque(ArrayList<Account> accounts){
        ArrayList<Person> result = new ArrayList<>();
        if(accounts == null) return result;

        Set<Person> hasCheque = new HashSet<>();
        Set<Person> hasSavingsAndNoCheque = new HashSet<>();

        for(Account account : accounts){
            if(account instanceof ChequeAccount) hasCheque.add(account.getOwner());
            if(account instanceof SavingsAccount && !(account instanceof ChequeAccount)) hasSavingsAndNoCheque.add(account.getOwner());
        }

        for(Person person : hasSavingsAndNoCheque){
            if(!hasCheque.contains(person)){
                result.add(person);
            }
        }

        return result;
    }
    // Write your code here
}
