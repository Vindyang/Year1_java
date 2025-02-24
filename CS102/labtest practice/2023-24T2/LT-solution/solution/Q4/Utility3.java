import java.util.ArrayList;
import java.util.List;

public class Utility3 {
   public static List<Bag> getBagsWithOnlySwordsOrDarkArtifacts(List<Bag> bags) {
      var result = new ArrayList<Bag>();
      if (bags == null)
         return result;

      for (Bag bag : bags) {

         boolean onSwordsOrDarkArtifacts = true;
         if (bag.getItems().size() == 0)
            onSwordsOrDarkArtifacts = false;
         else {
            for (Item item : bag.getItems()) {
               if (!(item instanceof Sword || item instanceof DarkArtifact))
                  onSwordsOrDarkArtifacts = false;
               break;
            }
         }

         if (onSwordsOrDarkArtifacts)
            result.add(bag);
      }

      return result;
   }
}
