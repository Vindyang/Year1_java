/*
 * Name    :
 * Email ID:
*/

import java.util.Arrays;
import java.util.Comparator;

public class MonsterPowerComparator implements Comparator<Monster>{

   private String power;

   public MonsterPowerComparator(String power) {
      this.power = power;
   }

   public int compare(Monster monster1, Monster monster2){
      
      boolean hasMonster1 = hasPower(monster1);
      boolean hasMonster2 = hasPower(monster2);

      if(hasMonster1 && !hasMonster2) return -1;
      if(!hasMonster1 && hasMonster2) return 1;

      if(monster1.getWeakness().length !=  monster2.getWeakness().length)
      return Integer.compare(monster1.getWeakness().length, monster2.getWeakness().length);

      return monster1.getName().compareTo(monster2.getName());
   }

   private boolean hasPower(Monster m){
      for(String p : m.getPowers()){
         if(p.equals(this.power)){
            return true;
         }
      }
      return false;
   }

   // TODO
}
