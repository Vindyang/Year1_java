/*
 * Name    :
 * Email ID:
*/

import java.util.ArrayList;

public class Utility1 {
    public static ArrayList<Bag> getNonEmptyBags(ArrayList<Bag> bags) {
        ArrayList<Bag> result = new ArrayList<>();

        if (bags == null) {
            return null;
        } else if (bags.size() == 0) {
            return result;
        }

        for (Bag bag : bags) {
            if(bag.getItems().size() != 0){
                result.add(bag);
            }
        }

        return result;

    }
}
