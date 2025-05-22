// DO NOT EDIT

import java.util.ArrayList;

class PowerCmpUnitGrader {
   private String power;
   private String[] expectedAnswers;
   private double score;

   public PowerCmpUnitGrader(String power, String[] expectedAnswers, double score) {
      this.power = power;
      this.expectedAnswers = expectedAnswers;
      this.score = score;
   }

   public String getPower() {
      return power;
   }

   public String[] getExpectedAnswers() {
      return expectedAnswers;
   }

   public double getScore() {
      return score;
   }

   public double checkAnswer(ArrayList<Monster> monsters) {
      if (monsters == null || monsters.size() != expectedAnswers.length)
         return 0;

      for (int i = 0; i < expectedAnswers.length; i++) {
         String monStr = monsters.get(i).toString();
         String answer = expectedAnswers[i];

         if (!answer.equals(monStr)) {
            System.out.println("-- Mismatch entry " + i + " --");
            System.out.println("Expected: '" + answer + "'");
            System.out.println("Actual  : '" + monStr + "'");
            System.out.println();

            return 0;
         }
      }
      return score;
   }
}

public class GradePowerCmp {

   private static final boolean VERBOSE = true;

   public static void main(String[] args) {

      var monsters = new ArrayList<Monster>();
      monsters.add(new Monster("Ivysaurus", 3.25, 28, new String[] { "GrassG", "PoisonG" },
            new String[] { "FireG", "IceG", "FlyingG" }, "Venusaurs"));
      monsters.add(new Monster("Blahblahsaur", 4.33, 15, new String[] { "PsychicG", "PoisonG" },
            new String[] { "FireG" }));
      monsters.add(new Monster("DarkGVadar ", 3.58, 41, new String[] { "DarkG", "PsychicG" },
            new String[] { "LightG" }));
      monsters.add(new Monster("Envysaurus", 3.25, 28, new String[] { "PsychicG" },
            new String[] { "FireG", "IceG" }));
      monsters.add(new Monster("CharVadar ", 3.58, 41, new String[] { "FireG" },
            new String[] { "WaterG", "GroundG", "RockG" }, "CharDragon"));
      monsters.add(new Monster("BlastTort ", 5.25, 189, new String[] { "WaterG" },
            new String[] { "GrassG", "ElectricG" }));

      // Test Data
      PowerCmpUnitGrader[] graders = {
            new PowerCmpUnitGrader("NoSuchPower",
                  new String[] {
                        "Blahblahsaur [ 4.33ft, 15lbs, powers={PsychicG,PoisonG}, weakness={FireG} ]",
                        "DarkGVadar  [ 3.58ft, 41lbs, powers={DarkG,PsychicG}, weakness={LightG} ]",
                        "BlastTort  [ 5.25ft, 189lbs, powers={WaterG}, weakness={GrassG,ElectricG} ]",
                        "Envysaurus [ 3.25ft, 28lbs, powers={PsychicG}, weakness={FireG,IceG} ]",
                        "CharVadar  [ 3.58ft, 41lbs, powers={FireG}, weakness={WaterG,GroundG,RockG}, evolveTo=CharDragon ]",
                        "Ivysaurus [ 3.25ft, 28lbs, powers={GrassG,PoisonG}, weakness={FireG,IceG,FlyingG}, evolveTo=Venusaurs ]"
                  }, 1.5),
            new PowerCmpUnitGrader("PoisonG",
                  new String[] {
                        "Blahblahsaur [ 4.33ft, 15lbs, powers={PsychicG,PoisonG}, weakness={FireG} ]",
                        "Ivysaurus [ 3.25ft, 28lbs, powers={GrassG,PoisonG}, weakness={FireG,IceG,FlyingG}, evolveTo=Venusaurs ]",
                        "DarkGVadar  [ 3.58ft, 41lbs, powers={DarkG,PsychicG}, weakness={LightG} ]",
                        "BlastTort  [ 5.25ft, 189lbs, powers={WaterG}, weakness={GrassG,ElectricG} ]",
                        "Envysaurus [ 3.25ft, 28lbs, powers={PsychicG}, weakness={FireG,IceG} ]",
                        "CharVadar  [ 3.58ft, 41lbs, powers={FireG}, weakness={WaterG,GroundG,RockG}, evolveTo=CharDragon ]"
                  }, 0.5),
      };

      // conduct test
      double awarded = 0;
      double total = 0;
      for (int i = 0; i < graders.length; i++) {
         PowerCmpUnitGrader grader = graders[i];

         System.out.println("=== " + grader.getPower() + " ===");

         double testScore = 0;

         try {
            monsters.sort(new MonsterPowerComparator(grader.getPower()));
            if (VERBOSE) {
               for (Monster m : monsters) {
                  System.out.println(m);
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
