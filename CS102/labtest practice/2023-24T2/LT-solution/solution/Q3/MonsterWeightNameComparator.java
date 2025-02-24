import java.util.Comparator;

public class MonsterWeightNameComparator implements Comparator<Monster> {

   /**
    * Compare 2 monsters by weight in descending order; i.e. heavier monster comes
    * first.
    * If they have the same weight, compare by name in ascending order.
    *
    * @param monster1 Monster instance
    * @param monster2 Monster instance
    * @return
    *         if monster1 is "less" than monster2, return negative integer.
    *         if monster1 is "more" than monster2, return positive integer.
    *         Otherwise, return 0.
    */
   @Override
   public int compare(Monster monster1, Monster monster2) {
      double wgtDiff = monster1.getWeight() - monster2.getWeight();
      
      if (wgtDiff < -1)
         return 1;
      if (wgtDiff > 1)
         return -1;
      return monster1.getName().compareTo(monster2.getName());
   }

}
