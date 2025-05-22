// DO NOT EDIT

import java.util.ArrayList;

public class MonsterWeightNameComparatorTest {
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
            monsters.add(new Monster("Charaider ", 2.0, 18, new String[] { "Fire" },
                        new String[] { "Water", "Ground", "Rock" }, "CharVadar"));

            System.out.println("=== Sort monsters by weight desc then name asc ===");
            monsters.sort(new MonsterWeightNameComparator());

            for (Monster m : monsters) {
                  System.out.println(m.getWeight() + "lbs " + m.getName());
            }
      }

}
