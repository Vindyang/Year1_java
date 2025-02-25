/*
 * Name    :
 * Email ID:
*/

import java.util.*;

public class Utility3 {
    public static List<Bag> getBagsWithOnlySwordsOrDarkArtifacts(ArrayList<Bag> bags) {
        var result = new ArrayList<Bag>();
        if (bags == null) return result;

        for (Bag bag : bags) {
            boolean onlySwordsorDarkArtifacts = true;
            if (bag.getItems().size() == 0)
                onlySwordsorDarkArtifacts = false;
            else {
            for (Item item : bag.getItems()) {
                if (item instanceof Sword || item instanceof DarkArtifact)
                    onlySwordsorDarkArtifacts = false;
                break;
            }
        }
        if (onlySwordsorDarkArtifacts)
        result.add(bag);
        }
        return result;
    }
}
