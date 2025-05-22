/*
 * Name    :
 * Email ID:
*/

import java.util.ArrayList;
import java.util.List;

public class Utility2 {
    public static List<Bag> getBagsWithNoFamousNoDangerousObjects(ArrayList<Bag> bags){
        List<Bag> result = new ArrayList<>();

        if (bags == null) {
            return null;
        } else if (bags.size() == 0) {
            return result;
        }

        for(Bag bag : bags){
            boolean noFamousnoDangerous = false;
            for(Item item : bag.getItems()){
                if(!(item instanceof Famous || item instanceof Dangerous)){
                    noFamousnoDangerous = true;
                }
            }
            if(noFamousnoDangerous || bag.getItems().size() == 0){
                result.add(bag);
            }
        }

        return result;
    }
}
