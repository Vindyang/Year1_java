/*
 * Name    :
 * Email ID:
 */

import java.util.Comparator;

public class MonsterWeightNameComparator implements Comparator<Monster> {
   @Override
   public int compare(Monster monster1, Monster monster2){
      double wgtDiff = monster1.getWeight() - monster2.getWeight();

      if(wgtDiff < -1){
         return 1;
      }
      if(wgtDiff > 1){
         return -1;
      }
      return monster1.getName().compareTo(monster2.getName());
   }
}