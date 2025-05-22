/*
 * Name    :
 * Email ID:
*/

import java.util.ArrayList;
import java.util.List;

public class Utility4 {
    public static List<Person> getUniqueOwnersWithDangerousObjects(List<Bag> bags) {
        List<Person> result = new ArrayList<>();

        if (bags == null || bags.size() == 0) {
            return result;
        }

        for(Bag bag : bags){
            boolean hasDangerous = false;
            for(Item item : bag.getItems()){
                if(item instanceof Dangerous){
                    hasDangerous = true;
                }
            }
            if(hasDangerous && !result.contains(bag.getOwner())){
                result.add(bag.getOwner());
            }
        }

        return result;
    }
}
