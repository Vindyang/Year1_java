import java.util.Comparator;

public class MonsterPowerComparator implements Comparator<Monster> {

   private String power;

   public MonsterPowerComparator(String power) {
      this.power = power;
   }

   /**
    * Monsters with the specified power is "less than" monsters without the
    * specific powers.
    * When power-comparison is equal, compare their number of weakness ascending order.
    * If number of weakness is equal, compare by name in ascending order.
    
    * @param monster1
    * @param monster2
    * @return Positive number if monster1 is less than monster2.
    *         Negative number if monster1  is greater than monster2.
    *         Otherwise, 0
    */
   @Override
   public int compare(Monster monster1, Monster monster2) {

      boolean hasPower1 = hasPower(monster1);
      boolean hasPower2 = hasPower(monster2);

      if (hasPower1 && !hasPower2) return -1;
      if (!hasPower1 && hasPower2) return 1;

      // both has the specified power OR both do not.
      int weaknessDiff = monster1.getWeakness().length -  monster2.getWeakness().length ;

      if (weaknessDiff != 0) return weaknessDiff;

      return monster1.getName().compareTo(monster2.getName());
   }

   private boolean hasPower(Monster m) {
      for (String p : m.getPowers()) {
         if (power.equals(p))
            return true;
      }
      return false;
   }
}
