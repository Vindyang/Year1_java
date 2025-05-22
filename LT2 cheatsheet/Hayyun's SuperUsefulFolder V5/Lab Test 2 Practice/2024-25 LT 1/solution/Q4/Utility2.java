
import java.util.*;

public class Utility2 {
    public static ArrayList<Person> getPersonsWithSavingsButNoCheque(ArrayList<Account> accounts) {
        if (accounts == null) {
            return new ArrayList<>();
        }

        ArrayList<Person> peopleWithSavings = new ArrayList<>();
        ArrayList<Person> peopleWithCheque = new ArrayList<>();
        for (Account acct : accounts) {
            Person p = acct.getOwner();
            
            // add every unique person with savings account
            if (acct instanceof SavingsAccount && !peopleWithSavings.contains(p)) {
                peopleWithSavings.add(p);
            }

            // add every unique person with cheque account
            if (acct instanceof ChequeAccount && !peopleWithCheque.contains(p)) {
                peopleWithCheque.add(p);
            }
        }

        ArrayList<Person> result = new ArrayList<>();
        for (Person p : peopleWithSavings) {

            // in the list of people with savings account, 
            // find those without cheque account
            if(!peopleWithCheque.contains(p) && !result.contains(p)) {
                result.add(p);
            }
        }

        return result;
    }
}
