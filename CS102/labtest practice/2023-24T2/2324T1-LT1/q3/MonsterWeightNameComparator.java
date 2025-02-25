/*
 * Name    :Vindy Ariya Anggiono
 * Email ID:01484332
 */
import java.util.Comparator;

public class MonsterWeightNameComparator implements Comparator<Monster> {

   // TODO
   public int compare(Monster monster1, Monster monster2) {
      double compareweight = monster1.getWeight() - monster2.getWeight();

      if ( compareweight < -1 )
         return 1;
      if ( compareweight > -1)
         return -1;
      
      return monster1.getName().compareTo(monster2.getName());
   }
}
