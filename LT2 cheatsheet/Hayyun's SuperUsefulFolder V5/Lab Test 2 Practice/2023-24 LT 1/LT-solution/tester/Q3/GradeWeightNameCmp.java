// DO NOT EDIT

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class MonsterWgtName {
   private int weight;
   private String name;

   public MonsterWgtName(int weight, String name) {
      this.weight = weight;
      this.name = name;
   }

   public int getWeight() {
      return weight;
   }

   public String getName() {
      return name;
   }

   @Override
   public String toString() {
      return weight + ", " + name;
   }
}

class WeightNameCmpUnitGrader {
   private String title;
   private Monster[] testMonsters;
   private MonsterWgtName[] expectedAnswers;
   private double score;

   public WeightNameCmpUnitGrader(String title, Monster[] testMonsters, MonsterWgtName[] expectedAnswers,
         double score) {
      this.title = title;
      this.testMonsters = testMonsters;
      this.expectedAnswers = expectedAnswers;
      this.score = score;
   }

   public String getTitle() {
      return title;
   }

   public List<Monster> cloneTestMonsters() {
      return Arrays.asList(testMonsters);
   }

   public MonsterWgtName[] getExpectedAnswers() {
      return expectedAnswers;
   }

   public double getScore() {
      return score;
   }

   public double checkAnswer(List<Monster> monsters) {
      if (monsters == null || monsters.size() != expectedAnswers.length)
         return 0;

         for (int i = 0; i < expectedAnswers.length; i++) {
         Monster m = monsters.get(i);
         MonsterWgtName expAns = expectedAnswers[i];

         if (m.getWeight() != expAns.getWeight() || !expAns.getName().equals(m.getName())) {
            System.out.println("-- Mismatch entry " + i + " --");
            System.out.println("Expected: " + expAns.getWeight() + "lbs '" + expAns.getName() + "'");
            System.out.println("Actual  : " + m.getWeight() + "lbs '" + m.getName() + "'");
            System.out.println();

            return 0;
         }
      }
      return score;
   }
}

public class GradeWeightNameCmp {
   private static final boolean VERBOSE = true;

   public static void main(String[] args) {

      WeightNameCmpUnitGrader[] graders = {
            new WeightNameCmpUnitGrader("All different weights",
                  new Monster[] {
                        new Monster("GIvysaurus", 3.25, 528, new String[] { "Grass", "Poison" },
                              new String[] { "Fire", "Ice", "Flying" }, "GVenusaurs"),
                        new Monster("GBlahblahsaur", 4.33, 515, new String[] { "Psychic", "Poison" },
                              new String[] { "Fire" }),
                        new Monster("GDarkVadar", 3.58, 541, new String[] { "Dark", "Psychic" },
                              new String[] { "Light" }),
                        new Monster("GCharaider", 2.0, 518, new String[] { "Fire" },
                              new String[] { "Water", "Ground", "Rock" }, "GCharVadar"),
                  },
                  new MonsterWgtName[] {
                        new MonsterWgtName(541, "GDarkVadar"),
                        new MonsterWgtName(528, "GIvysaurus"),
                        new MonsterWgtName(518, "GCharaider"),
                        new MonsterWgtName(515, "GBlahblahsaur"),
                  }, 2.5),
            new WeightNameCmpUnitGrader("Have equal weights",
                  new Monster[] {
                        new Monster("GIvysaurus", 3.25, 528, new String[] { "Grass", "Poison" },
                              new String[] { "Fire", "Ice", "Flying" }, "GVenusaurs"),
                        new Monster("GBlahblahsaur", 4.33, 515, new String[] { "Psychic", "Poison" },
                              new String[] { "Fire" }),
                        new Monster("GDarkVadar", 3.58, 541, new String[] { "Dark", "Psychic" },
                              new String[] { "Light" }),
                        new Monster("GCharaider", 2.0, 518, new String[] { "Fire" },
                              new String[] { "Water", "Ground", "Rock" }, "GCharVadar"),
                        new Monster("GEnvysaurus", 3.25, 528, new String[] { "Psychic" },
                              new String[] { "Fire", "Ice" }),
                        new Monster("GCharVadar", 3.58, 541, new String[] { "Fire" },
                              new String[] { "Water", "Ground", "Rock" }, "GCharDragon"),
                  },
                  new MonsterWgtName[] {
                        new MonsterWgtName(541, "GCharVadar"),
                        new MonsterWgtName(541, "GDarkVadar"),
                        new MonsterWgtName(528, "GEnvysaurus"),
                        new MonsterWgtName(528, "GIvysaurus"),
                        new MonsterWgtName(518, "GCharaider"),
                        new MonsterWgtName(515, "GBlahblahsaur")
                  }, 2.5),
      };

      // Conduct tests

      double awarded = 0;
      double total = 0;

      for (int i = 0; i < graders.length; i++) {
         WeightNameCmpUnitGrader grader = graders[i];

         System.out.println("=== " + grader.getTitle() + " ===");
         List<Monster> monsters = grader.cloneTestMonsters();

         double testScore = 0;
         try {
            var comparator = new MonsterWeightNameComparator();
            monsters.sort(comparator);
            if (VERBOSE) {
               for (Monster m : monsters) {
                  System.out.println(m.getWeight() + ", " + m.getName());
               }
            }

            testScore = grader.checkAnswer(monsters);
         } catch (Throwable throwable) {
            throwable.printStackTrace();
         }
         System.out.println("Test " + (i + 1) + ": " + testScore + "/" + grader.getScore());
         System.out.println();

         awarded += testScore;
         total += grader.getScore();

      }

      System.out.println("Total: " + awarded + "/" + total);

   }

}
