import java.util.ArrayList;

public class Utility1 {
   /**
    * Get all non-empty bags, i.e. contain 1 or more items
    * 
    * @param bags
    * @return ArrayList of non-empty bags.
    *         If all bags contain items, return an empty ArrayList.
    */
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