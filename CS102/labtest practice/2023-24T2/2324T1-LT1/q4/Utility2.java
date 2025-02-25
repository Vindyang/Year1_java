/*
 * Name    :
 * Email ID:
*/

import java.util.*;

public class Utility2 {
    public static ArrayList<Bag> getBagsWithNoFamousNoDangerousObjects(ArrayList<Bag> bags) {
        var result = new ArrayList<Bag>();
        if (bags == null) return result;

        for (Bag bag : bags) {
            boolean noFamousNoDangerous = true;
            for (Item item : bag.getItems()) {
                if (item instanceof Famous || item instanceof Dangerous) 
                    noFamousNoDangerous = false;
                break;
                
            }
            if (noFamousNoDangerous) result.add(bag);
        }
        return result;
    }
}
