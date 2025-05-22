import java.util.ArrayList;

public class Utility3 {
    public static ArrayList<Person> getPersonsWithAtLeast(ArrayList<Account> accounts, double minAmount) {
        ArrayList<Person> result = new ArrayList<Person>();
        if (accounts == null) {
            return result;
        }

        ArrayList<Person> people = new ArrayList<>();
        for (Account acct : accounts) {
            Person person = acct.getOwner();
            
            // add every unique person 
            if (!people.contains(person)) {
                people.add(person);
            }
        }

        for (Person person : people) {
            double total = 0;

            // find all of his account and add up the balances
            for (Account acct : accounts) {
                if (acct.getOwner() == person) {
                    total += acct.getBalance();
                }
            }

            if (total >= minAmount) {
                result.add(person);
            }
        }
        return result;
    }
}
