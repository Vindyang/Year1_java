/*
 * Name    :
 * Email ID:
*/
import java.util.*;

public class Utility3 {
    public static ArrayList<Person> getPersonsWithAtLeast(ArrayList<Account> accounts, double minAmount){
        ArrayList<Person> result = new ArrayList<>();
        if(accounts == null) return result;

        Map<Person, Double> totalBalance = new HashMap<>();

        for(Account account : accounts){
            Person key = account.getOwner();
            double value = account.getBalance();
            if(totalBalance.containsKey(key)){
                value += totalBalance.get(key);
            }
            totalBalance.put(key, value);
        }
        
        for(Map.Entry<Person, Double> entry : totalBalance.entrySet()){
            Person key = entry.getKey();
            Double value = entry.getValue();
            if(value >= minAmount){
                result.add(key);
            }
        }

        //Collections.sort(result, Comparator.comparing(Person::getName));
        result.sort((p1, p2) -> p1.getName().compareTo(p2.getName()));

        return result;
    }
    // Write your code here
}
