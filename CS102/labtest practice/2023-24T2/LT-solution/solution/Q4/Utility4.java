import java.util.ArrayList;
import java.util.List;

public class Utility4 {

   public static List<Person> getUniqueOwnersWithDangerousObjects(List<Bag> bags) {
      if (bags == null)
         return new ArrayList<Person>();

      var result = new ArrayList<Person>();

      for (Bag bag : bags) {
         boolean hasDangerous = false;
         for (Item item : bag.getItems()) {
            if (item instanceof Dangerous) {
               hasDangerous = true;
               break;
            }
         }

         if (hasDangerous) {
            Person owner = bag.getOwner();

            boolean found = false;
            for(var p: result) {
               if (p.equals(owner)) {
                  found = true;
                  break;
               }
            }
            
            if (!found) result.add(owner);
         }
      }
      return result;
   }
}
