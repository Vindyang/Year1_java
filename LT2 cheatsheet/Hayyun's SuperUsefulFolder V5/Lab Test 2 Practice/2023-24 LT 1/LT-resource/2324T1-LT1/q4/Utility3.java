/*
 * Name    :
 * Email ID:
*/

import java.util.ArrayList;
import java.util.List;

public class Utility3 {
    public static List<Bag> getBagsWithOnlySwordsOrDarkArtifacts(List<Bag> bags) {
        List<Bag> result = new ArrayList<>();

        if (bags == null) {
            return null;
        } else if (bags.size() == 0) {
            return result;
        }

        for(Bag bag : bags){
            boolean hasSwordOrDarkArtifacts = false;
            for(Item item : bag.getItems()){
                if(item instanceof Sword || item instanceof DarkArtifact){
                    hasSwordOrDarkArtifacts = true;
                }
            }
            if(hasSwordOrDarkArtifacts){
                result.add(bag);
            }
        }

        return result;
    }
}
