/*
 * Name    :
 * Email ID:
*/
import java.util.*;
/*
 *  Implement class Utility1 that has a static method getNonEmptyBags()
1. 2. 3. Takes in one parameter bags of type ArrayList<Bag>
Find all Bag instances in the parameter bags with 1 or more Item objects.
Return them in an ArrayList<Bag>.
 */
public class Utility1 {
    public static ArrayList<Bag> getNonEmptyBags(ArrayList<Bag> bags) {
        var result = new ArrayList<Bag>();
        if (bags == null) return result;

        for (var bag : bags) {
            if (bag.getItems().size() > 0)
            result.add(bag);
        }
        return result;
    }
}
