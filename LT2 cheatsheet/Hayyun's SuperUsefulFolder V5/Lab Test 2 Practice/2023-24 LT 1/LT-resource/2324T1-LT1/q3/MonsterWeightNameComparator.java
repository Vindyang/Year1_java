/*
 * Name    :
 * Email ID:
 */

import java.util.Comparator;

public class MonsterWeightNameComparator implements Comparator<Monster> {
   public int compare(Monster monster1, Monster monster2) {
      if (monster1.getWeight() != monster2.getWeight()) {
         return Integer.compare(monster2.getWeight(), monster1.getWeight());
      }
      return monster1.getName().compareTo(monster2.getName());
   }
   // TODO
}
