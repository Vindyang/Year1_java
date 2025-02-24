// DO NOT EDIT

import java.util.ArrayList;

public class MonsterPowerComparatorTest {

   public static void main(String[] args) {

      var monsters = new ArrayList<Monster>();

      monsters.add(new Monster("Ivysaurus", 3.25, 28, new String[] { "Grass", "Poison" },
            new String[] { "Fire", "Ice", "Flying" }, "Venusaurs"));
      monsters.add(new Monster("Blahblahsaur", 4.33, 15, new String[] { "Psychic", "Poison" },
            new String[] { "Fire" }));
      monsters.add(new Monster("DarkVadar ", 3.58, 41, new String[] { "Dark", "Psychic" },
            new String[] { "Light" }));
      monsters.add(new Monster("Envysaurus", 3.25, 28, new String[] { "Psychic" },
            new String[] { "Fire", "Ice" }));
      monsters.add(new Monster("CharVadar ", 3.58, 41, new String[] { "Fire" },
            new String[] { "Water", "Ground", "Rock" }, "CharDragon"));
      monsters.add(new Monster("BlastTort ", 5.25, 189, new String[] { "Water" },
            new String[] { "Grass", "Electric" }));


      String[] powerList = { "Nuclear", "Poison" };
      for (String power : powerList) {
         
         System.out.println("=== Monsters with " + power + " powers come first ===");
         monsters.sort(new MonsterPowerComparator(power));

         for (Monster m : monsters) {
            System.out.println(m.getName() + " {"
                  + String.join(",", m.getPowers()) + "} #weakness="
                  + m.getWeakness().length);
         }
         System.out.println();
      }

   }

}
