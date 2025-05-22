/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class Utility3 {
    public static ArrayList<Person> getPersonsWithAtLeast(ArrayList<Account> accounts, double minAmount){
        ArrayList<Person> result  = new ArrayList<>();
        if(accounts == null) return result;

        Map<Person,Double> totalBalance = new HashMap<>();

        for(Account account : accounts){
            //System.out.println(account.getOwner() + " " + account.getBalance());
            double value = account.getBalance();
            if(totalBalance.containsKey(account.getOwner())){
                value+= totalBalance.get(account.getOwner());
            }
            totalBalance.put(account.getOwner(), value);
        }

        for(Map.Entry<Person,Double> entry : totalBalance.entrySet()){
            Person key = entry.getKey();
            Double value = entry.getValue();
            if(value >= minAmount)result.add(key);
        }

        Collections.sort(result, Comparator.comparing(Person::getName));

        return result;
    }
    // Write your code here
}
